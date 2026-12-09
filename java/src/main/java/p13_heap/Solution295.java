package p13_heap;

import java.util.PriorityQueue;

/**
 * 数据流的中位数
 */
class MedianFinder {
    private final PriorityQueue<Integer> left = new PriorityQueue<>((a, b) -> b - a);
    private final PriorityQueue<Integer> right = new PriorityQueue<>();

    public MedianFinder() {

    }

    public void addNum(int num) {
        if (left.size() == right.size()) {
            right.offer(num);
            left.offer(right.poll());
        } else {
            left.offer(num);
            right.offer(left.poll());
        }
    }

    public double findMedian() {
        if (left.size() == right.size()) {
            return (left.peek() + right.peek()) / 2.0;
        }
        return left.peek();
    }
}

/*
用一个大顶堆存左半边的部分，用一个小顶堆存右半边的部分。
规定：两个堆的size应该尽可能的相同。如果总的个数是奇数，那就让左边多一点。
对于每次添加新的数，进行一次判断：
如果左右的size是一样的，那就先给右边offer，然后把右边最小的放进左边；
如果size不一样，那就先给左边offer，然后把左边最大的放到右边。

最后，就可以很方便的从这两个堆中获取有关于中位数的那两个数。
 */