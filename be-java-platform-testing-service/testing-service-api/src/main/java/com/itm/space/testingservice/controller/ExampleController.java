package com.itm.space.testingservice.controller;

import static com.itm.space.testingservice.constant.ApiConstant.EXAMPLE_URL;
import com.itm.space.testingservice.model.request.ExampleRequest;
import com.itm.space.testingservice.model.response.ExampleResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping(EXAMPLE_URL)
public interface ExampleController {

  @PostMapping
  ExampleResponse exampleRequest(@RequestBody ExampleRequest request);
}