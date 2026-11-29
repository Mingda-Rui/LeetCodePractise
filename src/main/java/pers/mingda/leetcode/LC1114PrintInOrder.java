package pers.mingda.leetcode;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class LC1114PrintInOrder {
}

class LC1114Foo {

  ReentrantLock lock = new ReentrantLock();
  Condition afterFirst = lock.newCondition();
  Condition afterSecond = lock.newCondition();
  AtomicInteger ai = new AtomicInteger(0);

  public LC1114Foo() {

  }

  public void first(Runnable printFirst) throws InterruptedException {
    lock.lock();
    afterFirst.signal();
    // printFirst.run() outputs "first". Do not change or remove this line.
    printFirst.run();
    ai.incrementAndGet();
    lock.unlock();
  }

  public void second(Runnable printSecond) throws InterruptedException {
    lock.lock();
    while (ai.get() != 1) {
      afterFirst.await();
    }

    // printSecond.run() outputs "second". Do not change or remove this line.
    printSecond.run();
    afterSecond.signal();
    ai.incrementAndGet();
    lock.unlock();
  }

  public void third(Runnable printThird) throws InterruptedException {
    lock.lock();
    while (ai.get() != 2) {
      afterSecond.await();
    }
    // printThird.run() outputs "third". Do not change or remove this line.
    printThird.run();
    lock.unlock();
  }
}

class LC1114CountDownLatchFoo {

  private final CountDownLatch firstLatch;
  private final CountDownLatch secondLatch;

  public LC1114CountDownLatchFoo() {
    this.firstLatch = new CountDownLatch(1);
    this.secondLatch = new CountDownLatch(1);
  }

  public void first(Runnable printFirst) throws InterruptedException {
    // printFirst.run() outputs "first". Do not change or remove this line.
    printFirst.run();
    firstLatch.countDown();
  }

  public void second(Runnable printSecond) throws InterruptedException {
    firstLatch.await();
    // printSecond.run() outputs "second". Do not change or remove this line.
    printSecond.run();
    secondLatch.countDown();
  }

  public void third(Runnable printThird) throws InterruptedException {
    secondLatch.await();
    // printThird.run() outputs "third". Do not change or remove this line.
    printThird.run();
  }
}