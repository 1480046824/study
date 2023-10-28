package com.yq.heap;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.function.Consumer;


@SpringBootTest
class HeapApplicationTests {

    @Test
    void contextLoads() {
        MaxHeap maxHeap = new MaxHeap();
        maxHeap.offer(10);
        maxHeap.offer(8);
        maxHeap.offer(2);
        maxHeap.offer(11);
        maxHeap.offer(19);
        maxHeap.offer(6);
        maxHeap.offer(12);
        maxHeap.offer(20);
        maxHeap.loop(new Consumer<Integer>() {
            @Override
            public void accept(Integer integer) {
                System.out.println(integer);
            }
        });
    }

}
