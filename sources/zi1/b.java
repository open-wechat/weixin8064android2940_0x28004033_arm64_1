package zi1;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public d f444954a = null;

    /* renamed from: b, reason: collision with root package name */
    public double f444955b = 0.0d;

    /* renamed from: c, reason: collision with root package name */
    public String f444956c = "";

    public boolean equals(Object obj) {
        d dVar = this.f444954a;
        if (dVar == null || obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Arrays.equals(((b) obj).f444954a.f444960b.f444997c, dVar.f444960b.f444997c);
    }

    public int hashCode() {
        d dVar = this.f444954a;
        if (dVar == null) {
            return 0;
        }
        return Arrays.hashCode(dVar.f444960b.f444997c);
    }
}
