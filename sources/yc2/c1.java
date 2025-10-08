package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class c1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c1[] f433768d;

    static {
        c1[] c1VarArr = {new c1("TYPE", 0, "type"), new c1("DOC", 1, "doc"), new c1("LIVE_VERSION", 2, "live_version"), new c1("TITLE_BEFORE", 3, "title_before"), new c1("TITLE_AFTER", 4, "title_after"), new c1("DESCRIBE_BEFORE", 5, "describe_before"), new c1("DESCRIBE_AFTER", 6, "describe_after")};
        f433768d = c1VarArr;
        wh5.b.a(c1VarArr);
    }

    public c1(String str, int i16, String str2) {
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) f433768d.clone();
    }
}
