package zd2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import wq4.xt5;

/* loaded from: classes3.dex */
public final class r5 extends e {

    /* renamed from: f, reason: collision with root package name */
    public int f444058f;

    /* renamed from: g, reason: collision with root package name */
    public int f444059g;

    /* renamed from: h, reason: collision with root package name */
    public String f444060h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f444061i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f444062m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f444058f = -1;
        this.f444059g = -1;
        this.f444060h = "";
        this.f444061i = Collections.synchronizedMap(new HashMap());
    }

    public final void A3() {
        synchronized (this.f444061i) {
            com.tencent.mm.sdk.platformtools.m2.j("LiveSEISeqSlice", "clearCurrentSEIInfo curMinSEISeq: " + this.f444058f + " curMaxSEISeq: " + this.f444059g + " size: " + this.f444061i.size(), null);
            this.f444061i.clear();
        }
        this.f444058f = -1;
        this.f444059g = -1;
        com.tencent.mm.sdk.platformtools.m2.j("LiveSEISeqSlice", "set switch stream: false", null);
        this.f444062m = false;
    }

    public final String B3(Map map) {
        kotlin.jvm.internal.o.g(map, "<this>");
        StringBuilder sb6 = new StringBuilder();
        sb6.append("size: " + map.size() + ", [ ");
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            sb6.append("seq: " + ((xt5) ((Map.Entry) it.next()).getValue()).getLong(1) + ' ');
        }
        sb6.append(" ]");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        A3();
    }
}
