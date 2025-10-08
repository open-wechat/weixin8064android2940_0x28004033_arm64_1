package zk2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f445741d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f445742e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f445743f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(s3 s3Var, Bitmap bitmap, View view) {
        super(0);
        this.f445741d = s3Var;
        this.f445742e = bitmap;
        this.f445743f = view;
    }

    @Override // di5.a
    public Object invoke() {
        s3 s3Var = this.f445741d;
        s3Var.f445779c.setImageBitmap(this.f445742e);
        s3Var.f445777a.setVisibility(0);
        View cartIv = s3Var.f445780d;
        kotlin.jvm.internal.o.f(cartIv, "cartIv");
        int[] iArrS = ah0.v.s(cartIv);
        Integer numP = ph5.z.P(iArrS, 0);
        if (numP != null) {
            float fIntValue = numP.intValue();
            Integer numP2 = ph5.z.P(iArrS, 1);
            if (numP2 != null) {
                float fIntValue2 = numP2.intValue();
                int[] iArrS2 = ah0.v.s(this.f445743f);
                Integer numP3 = ph5.z.P(iArrS2, 0);
                if (numP3 != null) {
                    float fIntValue3 = numP3.intValue();
                    Integer numP4 = ph5.z.P(iArrS2, 1);
                    if (numP4 != null) {
                        float fIntValue4 = numP4.intValue();
                        float width = (fIntValue + (cartIv.getWidth() / 2)) - (r7.getWidth() / 2);
                        float height = (fIntValue2 + (cartIv.getHeight() / 2)) - (r7.getHeight() / 2);
                        ImageView imageView = s3Var.f445779c;
                        imageView.setTranslationX(fIntValue3);
                        imageView.setTranslationY(fIntValue4);
                        Path path = new Path();
                        path.moveTo(0.0f, 0.0f);
                        path.cubicTo(0.15f, 0.0f, 0.58f, 1.0f, 1.0f, 1.0f);
                        PathInterpolator pathInterpolator = new PathInterpolator(path);
                        Path path2 = new Path();
                        path2.moveTo(0.0f, 0.0f);
                        path2.cubicTo(0.2f, 0.0f, 0.2f, 1.0f, 1.0f, 1.0f);
                        PathInterpolator pathInterpolator2 = new PathInterpolator(path2);
                        Path path3 = new Path();
                        path3.moveTo(0.0f, 0.0f);
                        path3.cubicTo(0.42f, 0.0f, 0.58f, 1.0f, 1.0f, 1.0f);
                        PathInterpolator pathInterpolator3 = new PathInterpolator(path3);
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationX", fIntValue3, width);
                        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "translationY", fIntValue4, height);
                        objectAnimatorOfFloat2.setInterpolator(pathInterpolator2);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "scaleX", 0.8f, 0.0f);
                        objectAnimatorOfFloat3.setInterpolator(pathInterpolator3);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, "scaleY", 0.8f, 0.0f);
                        objectAnimatorOfFloat4.setInterpolator(pathInterpolator3);
                        Path path4 = new Path();
                        path4.moveTo(0.0f, 0.0f);
                        path4.cubicTo(0.0f, 0.0f, 0.58f, 1.0f, 1.0f, 1.0f);
                        PathInterpolator pathInterpolator4 = new PathInterpolator(path4);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 0.8f);
                        objectAnimatorOfFloat5.setInterpolator(pathInterpolator4);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 0.8f);
                        objectAnimatorOfFloat6.setInterpolator(pathInterpolator4);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                        animatorSet.setDuration(200L);
                        animatorSet.addListener(new p3(s3Var));
                        animatorSet.addListener(new o3(s3Var));
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playSequentially(animatorSet, animatorSet2);
                        animatorSet3.setDuration(400L);
                        animatorSet3.addListener(new n3(s3Var));
                        animatorSet3.start();
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
