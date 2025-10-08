package ys;

import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes7.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f439053a;

    /* renamed from: b, reason: collision with root package name */
    public final String f439054b;

    /* renamed from: c, reason: collision with root package name */
    public final qn4.a f439055c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f439056d;

    /* renamed from: e, reason: collision with root package name */
    public final l f439057e;

    /* renamed from: f, reason: collision with root package name */
    public final String f439058f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f439059g;

    public p(String fromUsername, String toUsername, qn4.a msgXmlObj, WeakReference flowApiRef, l lVar) {
        kotlin.jvm.internal.o.g(fromUsername, "fromUsername");
        kotlin.jvm.internal.o.g(toUsername, "toUsername");
        kotlin.jvm.internal.o.g(msgXmlObj, "msgXmlObj");
        kotlin.jvm.internal.o.g(flowApiRef, "flowApiRef");
        this.f439053a = fromUsername;
        this.f439054b = toUsername;
        this.f439055c = msgXmlObj;
        this.f439056d = flowApiRef;
        this.f439057e = lVar;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f439058f = string;
        this.f439059g = new LinkedHashMap();
    }
}
