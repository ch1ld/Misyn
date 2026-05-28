package service;

import com.misyn.chat.pojo.entity.ttt;
import com.misyn.chat.service.TestService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.net.http.HttpTimeoutException;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:spring/applicationContext.xml")
@Slf4j
public class TestServiceTest {
    @Autowired
    private TestService testService;

    @Test
    public void helloTest() {
        ttt t = testService.hello(1);
        log.info(t.getMsg());
        Assert.assertEquals("hello", t.getMsg());
    }
}
