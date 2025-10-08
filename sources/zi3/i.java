package zi3;

import android.content.res.AssetManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final i f445083d = new i();

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        String str = j.f445085b;
        if (w6.k(str)) {
            return;
        }
        j jVar = j.f445084a;
        AssetManager assets = a3.f181960a.getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        jVar.a(assets, "filters", str);
    }
}
