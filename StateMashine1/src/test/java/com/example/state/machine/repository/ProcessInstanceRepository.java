package com.example.state.machine.repository;

import com.example.state.machine.model.ProcessInstance;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessInstanceRepository extends MongoRepository<ProcessInstance, String> {
}
