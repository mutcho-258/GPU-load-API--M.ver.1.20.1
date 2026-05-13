package com.gpuloader.api;

import net.minecraft.resources.ResourceLocation;

/**
 * GPU-load 本体が導入されていない場合に使用されるNoOp（何もしない）実装。
 * API利用者はnullチェックなしで安全にメソッドを呼び出せます。
 * すべてのメソッドは安全に失敗し、副作用を持ちません。
 */
final class NoOpGPUComputeAPI implements IGPUComputeAPI {

    static final NoOpGPUComputeAPI INSTANCE = new NoOpGPUComputeAPI();

    private NoOpGPUComputeAPI() {}

    @Override
    public <T> void submitTask(IGPUTask<T> task) {
        // GPU不使用: タスクを即座に例外で完了させる
        task.getFuture().completeExceptionally(
                new UnsupportedOperationException("GPU-load is not installed. GPU tasks are not available."));
    }

    @Override
    public boolean isSupported() {
        return false;
    }

    @Override
    public int getOptimalWorkgroupSize() {
        return 0;
    }

    @Override
    public boolean registerShader(ResourceLocation id, String source) {
        return false;
    }

    @Override
    public boolean registerShader(ResourceLocation id, String source, ShaderCompileOptions options) {
        return false;
    }

    @Override
    public void dispatchShader(ResourceLocation id, int x, int y, int z) {
        // No-op
    }

    @Override
    public void useShader(ResourceLocation id) {
        // No-op
    }

    @Override
    public int getShaderProgramId(ResourceLocation id) {
        return -1;
    }

    @Override
    public String getGpuRenderer() {
        return "N/A (GPU-load not installed)";
    }

    @Override
    public String getGpuVendor() {
        return "N/A (GPU-load not installed)";
    }

    @Override
    public boolean isIntegratedGPU() {
        return false;
    }

    @Override
    public IPersistentBuffer createPersistentBuffer(int inputCapacity, int outputCapacity) {
        return new IPersistentBuffer() {
            @Override public void init() {}
            @Override public java.nio.ByteBuffer getWriteInputBuffer() { return null; }
            @Override public void bindInputBuffer(int bindingPoint) {}
            @Override public void bindOutputBuffer(int bindingPoint) {}
            @Override public void insertOutputFence() {}
            @Override public void swap() {}
            @Override public java.nio.ByteBuffer tryReadOutput(long timeoutNanos) { return null; }
            @Override public void finishRead() {}
            @Override public boolean isInitialized() { return false; }
            @Override public void cleanup() {}
        };
    }
}
