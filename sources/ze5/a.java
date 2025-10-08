package ze5;

import java.io.Serializable;

/* loaded from: classes9.dex */
public class a implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f444460d;

    /* renamed from: e, reason: collision with root package name */
    public String f444461e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f444462f;

    /* renamed from: g, reason: collision with root package name */
    public long f444463g;

    /* renamed from: h, reason: collision with root package name */
    public long f444464h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f444465i;

    /* renamed from: m, reason: collision with root package name */
    public Throwable f444466m;

    /* renamed from: n, reason: collision with root package name */
    public String f444467n;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("\nPatchResult: \n");
        stringBuffer.append("isSuccess:" + this.f444460d + "\n");
        stringBuffer.append("rawPatchFilePath:" + this.f444461e + "\n");
        stringBuffer.append("useEmergencyMode:" + this.f444462f + "\n");
        stringBuffer.append("costTime:" + this.f444463g + "\n");
        stringBuffer.append("dexoptTriggerTime:" + this.f444464h + "\n");
        stringBuffer.append("isOatGenerated:" + this.f444465i + "\n");
        if (this.f444467n != null) {
            stringBuffer.append("patchVersion:" + this.f444467n + "\n");
        }
        if (this.f444466m != null) {
            stringBuffer.append("Throwable:" + this.f444466m.getMessage() + "\n");
        }
        return stringBuffer.toString();
    }
}
