package yo2;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import bv4.n0;
import com.tencent.mm.ui.widget.MMEditText;
import wk5.i0;

/* loaded from: classes9.dex */
public final class c {

    /* renamed from: j */
    public static int f438187j = -1;

    /* renamed from: a */
    public final Context f438188a;

    /* renamed from: b */
    public StringBuilder f438189b;

    /* renamed from: c */
    public final SpannableStringBuilder f438190c;

    /* renamed from: d */
    public SpannableString f438191d;

    /* renamed from: e */
    public final SpannableStringBuilder f438192e;

    /* renamed from: f */
    public final CharacterStyle f438193f;

    /* renamed from: g */
    public int f438194g;

    /* renamed from: h */
    public int f438195h;

    /* renamed from: i */
    public int f438196i;

    public c(Context mContext) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f438188a = mContext;
        this.f438190c = new SpannableStringBuilder();
        this.f438192e = new SpannableStringBuilder();
        this.f438193f = new ForegroundColorSpan(-5066062);
        this.f438196i = 3;
    }

    public final void a(MMEditText mMEditText) {
        if (mMEditText == null) {
            return;
        }
        this.f438194g = mMEditText.getSelectionStart();
        this.f438195h = mMEditText.getSelectionEnd();
        this.f438189b = new StringBuilder(mMEditText.getText());
        if (i0.n(mMEditText.getText().toString(), "", true)) {
            this.f438190c.clear();
        }
        if (this.f438194g < 0) {
            this.f438194g = 0;
        }
        if (this.f438195h < 0) {
            this.f438195h = 0;
        }
    }

    public final void b(MMEditText mMEditText) {
        if (mMEditText == null) {
            return;
        }
        this.f438196i = 0;
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        String string = mMEditText.getText().toString();
        ((w90.e) xVar).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(this.f438188a, string);
        this.f438191d = spannableStringI;
        mMEditText.setText(spannableStringI);
        SpannableString spannableString = this.f438191d;
        kotlin.jvm.internal.o.d(spannableString);
        mMEditText.setSelection(spannableString.length());
    }

    public final void c(MMEditText mMEditText, String text, boolean z16) {
        int length;
        kotlin.jvm.internal.o.g(text, "text");
        if (mMEditText == null) {
            return;
        }
        if (this.f438189b == null) {
            throw new IllegalStateException("You should saveHistory before setText".toString());
        }
        int length2 = this.f438194g + text.length();
        SpannableStringBuilder spannableStringBuilder = this.f438190c;
        spannableStringBuilder.clear();
        SpannableStringBuilder spannableStringBuilder2 = this.f438192e;
        spannableStringBuilder2.clear();
        Context context = this.f438188a;
        if (z16) {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            StringBuilder sb6 = this.f438189b;
            kotlin.jvm.internal.o.d(sb6);
            int i16 = 0;
            CharSequence charSequenceSubSequence = sb6.subSequence(0, this.f438194g);
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, charSequenceSubSequence);
            this.f438191d = spannableStringI;
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) spannableStringI);
            if (spannableStringBuilder2 != null && text.length() != 0) {
                if (text.length() < this.f438196i) {
                    length = text.length();
                } else {
                    length = text.length();
                    i16 = length - this.f438196i;
                }
                spannableStringBuilder2.append((CharSequence) text).setSpan(this.f438193f, i16, length, 33);
            }
            SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilderAppend.append((CharSequence) spannableStringBuilder2);
            StringBuilder sb7 = this.f438189b;
            kotlin.jvm.internal.o.d(sb7);
            int i17 = this.f438195h;
            StringBuilder sb8 = this.f438189b;
            kotlin.jvm.internal.o.d(sb8);
            spannableStringBuilderAppend2.append(sb7.subSequence(i17, sb8.length()));
        } else {
            ((w90.e) ((x90.x) n0.c(x90.x.class))).getClass();
            SpannableString spannableStringI2 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, text);
            this.f438191d = spannableStringI2;
            spannableStringBuilder.append((CharSequence) spannableStringI2);
        }
        spannableStringBuilder.length();
        mMEditText.setText(spannableStringBuilder);
        if (length2 <= spannableStringBuilder.length()) {
            if (length2 == 0) {
                mMEditText.setSelection(spannableStringBuilder.length());
            } else {
                mMEditText.setSelection(length2);
            }
        }
    }
}
