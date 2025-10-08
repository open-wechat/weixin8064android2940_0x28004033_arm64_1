package z52;

import com.tencent.shadow.core.common.HostConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f441971d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f441972e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c[] f441973f;

    static {
        c cVar = new c(HostConstants.COMPONENT_DELEGATE, 0);
        f441971d = cVar;
        c cVar2 = new c("Text", 1);
        f441972e = cVar2;
        c[] cVarArr = {cVar, cVar2};
        f441973f = cVarArr;
        wh5.b.a(cVarArr);
    }

    public c(String str, int i16) {
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f441973f.clone();
    }
}
