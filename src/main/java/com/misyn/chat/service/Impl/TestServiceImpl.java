package com.misyn.chat.service.Impl;

import com.misyn.chat.pojo.entity.ttt;
import com.misyn.chat.mapper.TestMapper;
import com.misyn.chat.service.TestService;
import org.springframework.stereotype.Service;

@Service
public class TestServiceImpl implements TestService  {

    private final TestMapper testMapper;
    public TestServiceImpl(TestMapper testMapper) {
        this.testMapper = testMapper;
    }

    public ttt hello(Integer id) {
        return testMapper.getMsgById(id);
    }
}
