package zl1;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final int f446020d;

    /* renamed from: e, reason: collision with root package name */
    public final int f446021e;

    /* renamed from: f, reason: collision with root package name */
    public final String f446022f;

    /* renamed from: g, reason: collision with root package name */
    public final c f446023g;

    public f(int i16, int i17, String str, c cgi) {
        o.g(cgi, "cgi");
        StringBuilder sb6 = new StringBuilder("CgiException(errType:");
        sb6.append(i16);
        sb6.append(", errCode:");
        sb6.append(i17);
        sb6.append(", errMsg:");
        sb6.append(str == null ? "" : str);
        sb6.append(')');
        super(sb6.toString());
        this.f446020d = i16;
        this.f446021e = i17;
        this.f446022f = str;
        this.f446023g = cgi;
    }
}
