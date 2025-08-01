package com.acin.graphql.controller;

import java.util.List;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.acin.graphql.entity.GraphQlDemo;
import com.acin.graphql.repository.GraphQlRespository;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class GraphQlController {

	private final GraphQlRespository graphQlRespository;

	@QueryMapping
	public List<GraphQlDemo> getData() {
		return graphQlRespository.findAll();
	}

	@MutationMapping
	public GraphQlDemo addData(@Argument String id, @Argument String name, @Argument String age) {
		return graphQlRespository.save(new GraphQlDemo(id, name, age)); // You may want to use UUID here
	}

	@QueryMapping
	public GraphQlDemo getDataById(@Argument String id) {
		return graphQlRespository.findById(id).orElseThrow(() -> new RuntimeException("Record not found"));
	}

	@MutationMapping
	public boolean deleteDataById(@Argument String id) {
	    if (graphQlRespository.existsById(id)) {
	        graphQlRespository.deleteById(id);
	        return true;
	    }
	    return false;
	}

}
