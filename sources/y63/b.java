package y63;

/* loaded from: classes13.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f432385a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f432386b;

    /* renamed from: c, reason: collision with root package name */
    public int f432387c;

    /* renamed from: d, reason: collision with root package name */
    public int f432388d;

    /* renamed from: e, reason: collision with root package name */
    public int f432389e;

    /* renamed from: f, reason: collision with root package name */
    public int f432390f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f432391g;

    /* renamed from: h, reason: collision with root package name */
    public int f432392h;

    /* renamed from: i, reason: collision with root package name */
    public int f432393i;

    /* renamed from: j, reason: collision with root package name */
    public int f432394j;

    /* renamed from: k, reason: collision with root package name */
    public int f432395k;

    public b(int i16) {
        if (i16 == 1) {
            this.f432385a = 2;
            return;
        }
        if (i16 == 2) {
            this.f432385a = 4;
        } else if (i16 == 512) {
            this.f432385a = 3;
        } else if (i16 == 4) {
            this.f432385a = 8;
        }
    }

    public String toString() {
        return "VideoEditDetailData{scene=" + this.f432385a + ", isCancel=" + this.f432386b + ", rawDuration=" + this.f432387c + ", cropDuration=" + this.f432388d + ", emojiItemCount=" + this.f432389e + ", textItemCount=" + this.f432390f + ", isCrop=" + this.f432391g + ", undoCount=" + this.f432392h + ", doodleCount=" + this.f432393i + ", penColors=" + this.f432394j + ", textColor=" + this.f432395k + '}';
    }
}
