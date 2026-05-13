package com.gpuloader.api;

import java.nio.ByteBuffer;

/**
 * ゼロストール・ゼロコピーの非同期データ転送を可能にする Persistent Mapped Buffer のインターフェース。
 *
 * <p>このバッファはダブルバッファリング（またはマルチバッファリング）を内部で行い、
 * CPUとGPUが同時に異なるフレームのデータを読み書きできるようにします。</p>
 */
public interface IPersistentBuffer {

    /**
     * バッファを初期化します。
     * このメソッドは OpenGL コンテキストが有効なスレッドから呼び出す必要があります。
     */
    void init();

    /**
     * CPU から直接書き込み可能な ByteBuffer を取得します。
     * <p>書き込みが終わったら必ず位置（position）を反転（flip() または limit 設定）してください。</p>
     *
     * @return 書き込み用の ByteBuffer。未初期化またはマップ失敗時は null。
     */
    ByteBuffer getWriteInputBuffer();

    /**
     * CPU から GPU に送信する（書き込んだ）バッファを、指定した SSBO バインディングポイントにバインドします。
     * @param bindingPoint SSBO のバインディングポイント番号
     */
    void bindInputBuffer(int bindingPoint);

    /**
     * GPU から CPU が受け取る（読み取る）バッファを、指定した SSBO バインディングポイントにバインドします。
     * @param bindingPoint SSBO のバインディングポイント番号
     */
    void bindOutputBuffer(int bindingPoint);

    /**
     * GPU の計算ディスパッチ後、現在のバッファの書き込み完了を保証するフェンス（Sync オブジェクト）を挿入します。
     * 次フレーム以降で安全に読み取るために必要です。
     */
    void insertOutputFence();

    /**
     * 内部のバッファインデックスをスワップ（切り替え）します。
     * 通常、dispatch と {@link #insertOutputFence()} の直後に呼び出します。
     */
    void swap();

    /**
     * 前回のフレーム（またはそれ以前）の GPU 処理結果が格納されたバッファを非同期で読み取ります。
     *
     * @param timeoutNanos タイムアウト時間（ナノ秒）。0 を指定すると即座にリターン（ノンブロッキング）。
     * @return 読み取り可能な ByteBuffer。結果がまだ準備できていない場合は null。
     */
    ByteBuffer tryReadOutput(long timeoutNanos);

    /**
     * 読み取りが完了した後に呼び出し、内部のフェンスを解放します。
     */
    void finishRead();

    /**
     * @return バッファが初期化済みかどうか
     */
    boolean isInitialized();

    /**
     * リソースを解放します。Mod アンロード時や不要になった際に呼び出してください。
     * OpenGL コンテキストが有効なスレッドから呼び出す必要があります。
     */
    void cleanup();
}
