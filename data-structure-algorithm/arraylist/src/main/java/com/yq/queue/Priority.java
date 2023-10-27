package com.yq.queue;

import java.util.HashMap;
import java.util.Map;

public class Priority {
     Map<Object,Object> map = new HashMap<>();
     Object priority;
     Object value;

    public Priority(Object priority, Object value) {
        this.priority = priority;
        this.value = value;
        map.put(priority,value);
    }
}
