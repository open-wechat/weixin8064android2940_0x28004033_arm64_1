package z05;

import android.text.Spannable;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Spannable f440998a;

    /* renamed from: b, reason: collision with root package name */
    public final int f440999b;

    public b(Spannable spannable, int i16) {
        this.f440998a = spannable;
        this.f440999b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f440998a, bVar.f440998a) && this.f440999b == bVar.f440999b;
    }

    public int hashCode() {
        Spannable spannable = this.f440998a;
        return ((spannable == null ? 0 : spannable.hashCode()) * 31) + Integer.hashCode(this.f440999b);
    }

    public String toString() {
        return "EmojiProcessResult(resultSpannableString=" + ((Object) this.f440998a) + ", allTypeEmojiCount=" + this.f440999b + ')';
    }
}
