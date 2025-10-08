package zu1;

import android.content.Intent;
import com.tencent.mm.plugin.emojicapture.proxy.EmojiCaptureService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f447495a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList f447496b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public static final pj0.o f447497c;

    /* renamed from: d, reason: collision with root package name */
    public static final di5.a f447498d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f447499e;

    static {
        pj0.o oVar = new pj0.o(new qj0.g(new qj0.b(20, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "EmojiMix"));
        f447497c = oVar;
        f447498d = i.f447494d;
        f447499e = Collections.synchronizedList(new LinkedList());
        oVar.g(new h());
    }

    public final g a(int i16, long j16, String videoPath, a retriever, int i17, boolean z16, ou4.j jVar, EmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(retriever, "retriever");
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder();
        sb7.append(lq.s.f299225a.c() + "/temp/");
        sb7.append("capture_emoji/");
        String string = sb7.toString();
        w6.v(string);
        sb6.append(string);
        sb6.append("temp_gif");
        boolean z17 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        g gVar = new g(i16, j16, videoPath, sb6.toString(), retriever, i17, z16, jVar, !xu1.o.f427658b, emojiInfo);
        f447499e.add(gVar);
        f447497c.a(new m(gVar));
        f447496b.add(gVar);
        final di5.a aVar = f447498d;
        x3.l(new Runnable(aVar) { // from class: zu1.k

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f447500d;

            {
                kotlin.jvm.internal.o.g(aVar, "function");
                this.f447500d = aVar;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f447500d.invoke();
            }
        });
        oq4.l.A(new Intent(a3.f181960a, (Class<?>) EmojiCaptureService.class));
        return gVar;
    }
}
