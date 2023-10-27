package com.yq;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;

import java.util.concurrent.TimeUnit;

@SpringBootTest
class RedisApplicationTests {

	@Autowired
	private RedisTemplate<Object,Object> redisTemplate;
	/**
	 * redis中字符串类型常用命令
	 */
	@Test
	void operationsString() {
		//设置指定key的值
		ValueOperations<Object, Object> valueOperations = redisTemplate.opsForValue();
		valueOperations.set("java_string1","aaa1");
		//获取指定key值
		Object java_string = valueOperations.get("java_string1");
		System.out.println(java_string.toString());
		//设置指定key的值并设置过期时间
		valueOperations.set("java_String2","gae",30, TimeUnit.SECONDS);
		//当key不存在时设置key值
		valueOperations.setIfAbsent("java_string1","bbbb1");
	}
	/**
	 * redis中Hash类型常用命令
	 */
	@Test
	public void operationHash(){

	}
	/**
	 * redis中list类型常用命令
	 */
	@Test
	public void operationList(){

	}
	/**
	 * redis中set类型常用命令
	 */
	@Test
	public void operationSet(){

	}
	/**
	 * redis中zset类型常用命令
	 */
	@Test
	public void operationZSet(){

	}
	/**
	 * redis中通用指令
	 */
	@Test
	public void operationCommon(){

	}

}
