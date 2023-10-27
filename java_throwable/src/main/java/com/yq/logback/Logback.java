package com.yq.logback;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Logback {
    public static final Logger LOGGER = LoggerFactory.getLogger(Logback.class);
    public static void main(String[] args) {
      while(true) {
          try {
              LOGGER.warn("这时一个警告");
              LOGGER.debug("这是一个debug");
              LOGGER.info("这是一个信息");
              LOGGER.trace("这是一个跟踪信息");
              int i = 10 / 0;
          } catch (Throwable e) {
              e.printStackTrace();
              LOGGER.error("这是一个错误");
          }
      }
    }
}
