package y63;

/* loaded from: classes5.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f432383a;

    /* renamed from: b, reason: collision with root package name */
    public final int f432384b;

    public a(int i16) {
        this.f432384b = 2;
        if (i16 == 1) {
            this.f432383a = 1;
            return;
        }
        if (i16 == 2) {
            this.f432383a = 2;
            return;
        }
        if (i16 == 512) {
            this.f432384b = 1;
            this.f432383a = 2;
        } else if (i16 == 4) {
            this.f432383a = 4;
        }
    }

    public String toString() {
        return "VideoEditCountData{scene=" + this.f432383a + ", source=" + this.f432384b + '}';
    }
}
