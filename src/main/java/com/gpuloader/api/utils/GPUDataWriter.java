package com.gpuloader.api.utils;

import java.nio.ByteBuffer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Matrix4f;

/**
 * GPUのバッファ(std430 / std140)にJavaのオブジェクトを書き込むためのヘルパークラス。
 * リフレクションを使用せず、ByteBufferへ直接値を書き込むことで高速に動作します。
 */
public class GPUDataWriter {

    /**
     * std430アライメントに準拠し、Vec3(double)をvec3(float)として書き込みます。(16バイト境界)
     * GLSL: vec3 (12 bytes used, 4 bytes padding)
     * @param buffer 対象のバッファ
     * @param vec 書き込むVec3
     */
    public static void putVec3(ByteBuffer buffer, Vec3 vec) {
        buffer.putFloat((float) vec.x());
        buffer.putFloat((float) vec.y());
        buffer.putFloat((float) vec.z());
        buffer.putFloat(0.0f); // std430アライメントのためのパディング
    }

    /**
     * std430アライメントに準拠し、BlockPosをivec3として書き込みます。(16バイト境界)
     * GLSL: ivec3 (12 bytes used, 4 bytes padding)
     * @param buffer 対象のバッファ
     * @param pos 書き込むBlockPos
     */
    public static void putBlockPos(ByteBuffer buffer, BlockPos pos) {
        buffer.putInt(pos.getX());
        buffer.putInt(pos.getY());
        buffer.putInt(pos.getZ());
        buffer.putInt(0); // パディング
    }

    /**
     * Vector3fをvec3として書き込みます。(16バイト境界)
     * @param buffer 対象のバッファ
     * @param vec 書き込むVector3f
     */
    public static void putVector3f(ByteBuffer buffer, Vector3f vec) {
        buffer.putFloat(vec.x());
        buffer.putFloat(vec.y());
        buffer.putFloat(vec.z());
        buffer.putFloat(0.0f); // パディング
    }

    /**
     * Vector4fをvec4として書き込みます。(16バイト境界)
     * @param buffer 対象のバッファ
     * @param vec 書き込むVector4f
     */
    public static void putVector4f(ByteBuffer buffer, Vector4f vec) {
        buffer.putFloat(vec.x());
        buffer.putFloat(vec.y());
        buffer.putFloat(vec.z());
        buffer.putFloat(vec.w());
    }

    /**
     * Matrix4fをmat4として書き込みます。(64バイト境界)
     * GLSLのmat4は4つのvec4の配列として扱われます。JOMLのMatrix4fはデフォルトでColumn-majorなので、そのまま書き込めます。
     * @param buffer 対象のバッファ
     * @param mat 書き込むMatrix4f
     */
    public static void putMatrix4f(ByteBuffer buffer, Matrix4f mat) {
        mat.get(buffer); // JOMLのget(ByteBuffer)は現在のバッファ位置から書き込みます
        buffer.position(buffer.position() + 64); // 16 floats * 4 bytes
    }
}
