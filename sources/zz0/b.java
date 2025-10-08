package zz0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f448309d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f448310e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f448311f;

    static {
        b bVar = new b("JsApiAgree", 0);
        f448309d = bVar;
        b bVar2 = new b("CgiEnd", 1);
        f448310e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f448311f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f448311f.clone();
    }
}
