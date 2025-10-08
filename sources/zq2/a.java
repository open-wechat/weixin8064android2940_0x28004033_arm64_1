package zq2;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.pigeon.mm_foundation.FlutterFileHost;
import di5.l;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements FlutterFileHost, FlutterPlugin {
    @Override // com.tencent.pigeon.mm_foundation.FlutterFileHost
    public void createDirectory(String path, boolean z16, l callback) {
        o.g(path, "path");
        o.g(callback, "callback");
        if (!w6.v(path)) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Unable to create directory: ".concat(path))))));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            String strI = w6.i(path, true);
            o.d(strI);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(strI)));
        }
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterFileHost
    public void createFile(String path, l callback) {
        o.g(path, "path");
        o.g(callback, "callback");
        if (!w6.e(path)) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Unable to create file: ".concat(path))))));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            String strI = w6.i(path, true);
            o.d(strI);
            callback.invoke(Result.m310boximpl(Result.m311constructorimpl(strI)));
        }
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterFileHost
    public String getDefaultImageCacheDirectory() {
        String strI = w6.i(q7.b("flutter/cached_images_default"), false);
        m2.j("MicroMsg.FlutterFilePlugin", "getDefaultImageCacheDirectory: " + strI + ' ' + a3.f181960a.getCacheDir().getAbsolutePath(), null);
        if (strI != null) {
            return strI;
        }
        return a3.f181960a.getCacheDir().getAbsolutePath() + "/flutter/cached_images_default";
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterFileHost
    public String getGeneralCacheDirectory() {
        String strI = w6.i(q7.b("flutter_temp"), false);
        o.d(strI);
        return strI;
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterFileHost
    public String getRealPath(String path) {
        o.g(path, "path");
        String strI = w6.i(path, true);
        o.d(strI);
        return strI;
    }

    @Override // com.tencent.pigeon.mm_foundation.FlutterFileHost
    public String getStreamProfilerDirectory(boolean z16) {
        String strI = w6.i(q7.b(z16 ? "flutterPrivate/profiler" : "flutter/profiler"), true);
        o.d(strI);
        return strI;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FlutterFileHost.Companion companion = FlutterFileHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterFileHost.Companion.setUp$default(companion, binaryMessenger, this, null, 4, null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        o.g(binding, "binding");
        FlutterFileHost.Companion companion = FlutterFileHost.INSTANCE;
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        o.f(binaryMessenger, "getBinaryMessenger(...)");
        FlutterFileHost.Companion.setUp$default(companion, binaryMessenger, null, null, 4, null);
    }
}
