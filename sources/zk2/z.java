package zk2;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.widget.TextView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import qb2.nc;
import wq4.wv1;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f445886a = new z();

    public final Object a(TextView textView, long j16, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        textView.setText("x" + j16);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 1.3f);
        valueAnimatorOfFloat.addUpdateListener(new w(textView));
        valueAnimatorOfFloat.setDuration(80L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.3f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new w(textView));
        valueAnimatorOfFloat2.setDuration(40L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.start();
        animatorSet.addListener(new v(nVar));
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }

    public final long b(long j16, wv1 animInfo) {
        Map map;
        Long l16;
        kotlin.jvm.internal.o.g(animInfo, "animInfo");
        zd2.c6 c6Var = (zd2.c6) nc.f334681a.i(zd2.c6.class);
        if (c6Var != null && (map = c6Var.f443667v1) != null) {
            Map map2 = (Map) ((LinkedHashMap) map).get(Long.valueOf(j16));
            if (map2 != null && (l16 = (Long) map2.get(Integer.valueOf(animInfo.getInteger(4)))) != null) {
                return l16.longValue();
            }
        }
        return animInfo.getLong(2);
    }

    public final boolean c(long j16, wv1 wv1Var, String source) {
        kotlin.jvm.internal.o.g(source, "source");
        if (wv1Var == null) {
            return false;
        }
        long jB = b(j16, wv1Var);
        wv1Var.getLong(3);
        boolean zD = d(wv1Var.getInteger(5), jB, wv1Var.getLong(3));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShopCountDownAnimHelper", "isAnimValid from source " + source + ", startNum = " + jB + ", animInfo = " + wv1Var.toJSON() + ", valid = " + zD, null);
        return zD;
    }

    public final boolean d(int i16, long j16, long j17) {
        boolean z16 = true;
        if (i16 != 0 && (i16 == 1 ? j17 <= j16 : i16 != 2 || j17 >= j16)) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShopCountDownAnimHelper", "isNumChangeValid, startNum = " + j16 + ", endNum = " + j17 + ", expectedDirection = " + i16 + ", valid = " + z16, null);
        return z16;
    }

    /* JADX WARN: Path cross not found for [B:33:0x0135, B:37:0x0146], limit reached: 70 */
    /* JADX WARN: Path cross not found for [B:54:0x01c4, B:58:0x01db], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0142 A[PHI: r17 r18
  0x0142: PHI (r17v9 oh5.f0) = (r17v7 oh5.f0), (r17v10 oh5.f0) binds: [B:40:0x0159, B:34:0x0140] A[DONT_GENERATE, DONT_INLINE]
  0x0142: PHI (r18v8 long) = (r18v7 long), (r18v9 long) binds: [B:40:0x0159, B:34:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0175 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0243 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0244 -> B:17:0x006e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(android.widget.TextView r29, long r30, wq4.wv1 r32, java.lang.String r33, kotlin.coroutines.Continuation r34) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.z.e(android.widget.TextView, long, wq4.wv1, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Path cross not found for [B:35:0x0116, B:32:0x010a], limit reached: 52 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114 A[PHI: r9
  0x0114: PHI (r9v12 long) = (r9v11 long), (r9v14 long) binds: [B:38:0x0126, B:33:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x015c -> B:17:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(android.widget.TextView r24, wq4.wv1 r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: zk2.z.f(android.widget.TextView, wq4.wv1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
