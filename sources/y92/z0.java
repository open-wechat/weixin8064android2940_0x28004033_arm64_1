package y92;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class z0 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final Pattern f433228d = Pattern.compile("[a-zA-Z0-9\\u4E00-\\u9FA5]+");

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        if (charSequence == null) {
            return null;
        }
        if (this.f433228d.matcher(charSequence.subSequence(i16, i17).toString()).matches()) {
            return null;
        }
        return "";
    }
}
