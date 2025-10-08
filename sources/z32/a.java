package z32;

import wh5.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f441357d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f441358e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f441359f;

    static {
        a aVar = new a("None", 0);
        f441357d = aVar;
        a aVar2 = new a("Left", 1);
        a aVar3 = new a("Right", 2);
        f441358e = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f441359f = aVarArr;
        b.a(aVarArr);
    }

    public a(String str, int i16) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f441359f.clone();
    }
}
