package com.gpuloader.api;

import java.util.concurrent.CompletableFuture;

/**
 * GPUコンテキストで実行されるタスクのインターフェース。
 */
public interface IGPUTask<T> {
    /**
     * タスクの実行内容。レンダースレッド上で呼び出されます。
     */
    void execute();

    /**
     * タスクの結果を返すCompletableFuture。
     */
    CompletableFuture<T> getFuture();
}
