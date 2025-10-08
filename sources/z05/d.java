package z05;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.tencent.mm.feature.emoji.f1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.smiley.d0;
import com.tencent.mm.smiley.e0;
import com.tencent.mm.smiley.g;
import com.tencent.mm.smiley.i;
import com.tencent.mm.smiley.j1;
import com.tencent.mm.smiley.l1;
import com.tencent.mm.smiley.q0;
import com.tencent.mm.smiley.r;
import com.tencent.mm.smiley.s1;
import com.tencent.mm.smiley.w1;
import kotlin.jvm.internal.f0;

/* loaded from: classes10.dex */
public abstract class d {

    /* renamed from: a */
    public static c f441000a;

    public static CharSequence a(Context context, CharSequence charSequence) {
        c cVar = f441000a;
        if (cVar == null) {
            return charSequence;
        }
        ((f1) cVar).getClass();
        return w1.ga().sa(charSequence, true);
    }

    public static CharSequence b(CharSequence charSequence, boolean z16) {
        c cVar = f441000a;
        if (cVar == null) {
            return charSequence;
        }
        ((f1) cVar).getClass();
        return w1.ga().sa(charSequence, z16);
    }

    public static b c(View view, a aVar) {
        b bVar;
        if (f441000a == null) {
            return null;
        }
        w1 w1VarGa = w1.ga();
        w1VarGa.getClass();
        g gVarB = g.b();
        gVarB.getClass();
        CharSequence charSequence = aVar.f440990a;
        int i16 = aVar.f440993d;
        int i17 = aVar.f440994e;
        PInt pInt = new PInt(0);
        Spannable spannableString = aVar.f440995f ? charSequence instanceof SpannableString ? (SpannableString) charSequence : charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableString(charSequence) : null;
        int length = charSequence.length();
        int i18 = aVar.f440992c;
        int i19 = aVar.f440991b;
        if (length == 0 || spannableString == null) {
            bVar = new b(null, pInt.value);
        } else {
            if (aVar.f440996g) {
                for (q0 q0Var : (q0[]) spannableString.getSpans(0, charSequence.length(), q0.class)) {
                    spannableString.removeSpan(q0Var);
                }
            }
            i iVar = new i(gVarB, new PInt(0), i17, pInt, i16, spannableString, aVar);
            e0 e0Var = d0.f182747a;
            e0Var.getClass();
            new r(e0Var.f182759a).a(spannableString, i19, i18, iVar);
            bVar = new b(spannableString, pInt.value);
        }
        w1VarGa.aa(bVar.f440998a, i19, i18, aVar.f440993d);
        return bVar;
    }

    public static int d(Context context, String str, int i16) {
        c cVar = f441000a;
        if (cVar == null) {
            return i16;
        }
        ((f1) cVar).getClass();
        w1.ga().getClass();
        l1 l1Var = s1.a().f182903k;
        r rVar = new r(l1Var.f182824a);
        f0 f0Var = new f0();
        f0Var.f292775d = i16;
        int i17 = l1Var.f182825b;
        rVar.a(str, i16 - i17, i17 + i16, new j1(i16, f0Var));
        return f0Var.f292775d;
    }
}
