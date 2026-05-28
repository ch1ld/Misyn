package com.misyn.chat.mapper;

import com.misyn.chat.pojo.entity.ttt;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface TestMapper {
    @Select("select id, msg from ttt where id = #{id}")
    ttt getMsgById(@Param("id") Integer id);
}
