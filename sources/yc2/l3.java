package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l3[] f434084d;

    static {
        l3[] l3VarArr = {new l3("CHAT", 0, 1), new l3("CHAT_GROUP", 1, 2), new l3("SNS", 2, 3)};
        f434084d = l3VarArr;
        wh5.b.a(l3VarArr);
    }

    public l3(String str, int i16, int i17) {
    }

    public static l3 valueOf(String str) {
        return (l3) Enum.valueOf(l3.class, str);
    }

    public static l3[] values() {
        return (l3[]) f434084d.clone();
    }
}
