package yv2;

import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.plugin.game.ui.chat_tab.GameTabWidget2;
import com.tencent.mm.repairer.config.global.RepairerConfigRfxChatSwitch;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.MMPAGView;
import org.json.JSONException;
import rd5.t0;
import vv2.i3;
import wk5.i0;

/* loaded from: classes6.dex */
public class u extends FrameLayout {

    /* renamed from: d */
    public MMPAGView f440036d;

    /* renamed from: e */
    public ImageView f440037e;

    /* renamed from: f */
    public final Context f440038f;

    /* renamed from: g */
    public com.tencent.mm.ipcinvoker.r f440039g;

    /* renamed from: h */
    public final GameTabData2 f440040h;

    /* renamed from: i */
    public GameTabWidget2 f440041i;

    /* renamed from: m */
    public String f440042m;

    /* renamed from: n */
    public float f440043n;

    public u(Context context, GameTabData2 gameTabData2, String str) throws JSONException {
        String str2;
        super(context);
        this.f440043n = 1.0f;
        this.f440038f = context;
        this.f440040h = gameTabData2;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        GameTabWidget2 gameTabWidget2 = new GameTabWidget2(context);
        this.f440041i = gameTabWidget2;
        gameTabWidget2.b(gameTabData2, str);
        i3 i3Var = gameTabData2.f132716h;
        if (i3Var != null) {
            int i16 = i3Var.f386500d;
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            this.f440043n = Math.max(displayMetrics.widthPixels / (i16 * displayMetrics.density), this.f440043n);
            ImageView imageView = new ImageView(context);
            this.f440037e = imageView;
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            boolean z16 = true;
            ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (TypedValue.applyDimension(1, gameTabData2.f132716h.f386501e, getResources().getDisplayMetrics()) * this.f440043n));
            MMPAGView mMPAGView = new MMPAGView(context);
            this.f440036d = mMPAGView;
            mMPAGView.o(qy1.d.g().c(new RepairerConfigRfxChatSwitch()) == 1);
            this.f440036d.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f440036d.setClipToOutline(true);
            float f16 = getResources().getDisplayMetrics().density * 34.0f * this.f440043n;
            this.f440036d.setTranslationY(f16);
            this.f440037e.setTranslationY(f16);
            this.f440036d.setVisibility(8);
            this.f440037e.setVisibility(8);
            n nVar = new n(this);
            this.f440036d.setOnClickListener(nVar);
            this.f440037e.setOnClickListener(nVar);
            addView(this.f440036d, layoutParams);
            addView(this.f440037e, layoutParams);
            if (!x8.K0(gameTabData2.f132716h.f386503g)) {
                String str3 = gameTabData2.f132716h.f386503g;
                if (str3 != null && str3.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    str2 = null;
                } else {
                    String strD = vj0.b.D();
                    kotlin.jvm.internal.o.d(strD);
                    strD = i0.l(strD, "/", false) ? strD : strD.concat("/");
                    char[] cArr = z2.f182641a;
                    str2 = strD + "gametab/res/pag/" + z2.b(str3.getBytes()) + ".pag";
                }
                if (up4.a.b(str2)) {
                    ((t0) t0.f344539d).B(new o(this, new oh5.l(Boolean.TRUE, str2), 0));
                }
                Bundle bundle = new Bundle();
                bundle.putString("url", str3);
                bundle.putString("savePath", str2);
                p pVar = new p(this, str2, 0);
                this.f440039g = pVar;
                com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, bundle, t.class, pVar);
                this.f440042m = gameTabData2.f132716h.f386503g;
            } else if (!x8.K0(gameTabData2.f132716h.f386502f)) {
                a(gameTabData2.f132716h.f386502f);
                this.f440042m = gameTabData2.f132716h.f386502f;
            }
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 80;
        addView(this.f440041i, layoutParams2);
    }

    public final void a(String str) {
        if (!x8.K0(str) && this.f440037e.getTag() == null) {
            this.f440037e.setTag(str);
            this.f440037e.setVisibility(0);
            this.f440037e.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f440041i.setBackgroundResource(R.color.a9e);
            vu0.a.b().h(str, this.f440037e, new wu0.f().a());
        }
    }

    public void b() {
        int iC = nk.c(this.f440038f);
        float f16 = iC;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) ((TypedValue.applyDimension(1, this.f440040h.f132716h.f386501e, getResources().getDisplayMetrics()) * this.f440043n) + Math.max(f16 - ((getResources().getDisplayMetrics().density * 34.0f) * this.f440043n), 0.0f)));
        float fMax = Math.max(((getResources().getDisplayMetrics().density * 34.0f) * this.f440043n) - f16, 0.0f);
        this.f440036d.setTranslationY(fMax);
        this.f440037e.setTranslationY(fMax);
        this.f440036d.setLayoutParams(layoutParams);
        this.f440037e.setLayoutParams(layoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f440041i.getLayoutParams();
        marginLayoutParams.bottomMargin = iC;
        this.f440041i.setLayoutParams(marginLayoutParams);
        invalidate();
    }

    public GameTabWidget2 getGameTabWidget() {
        return this.f440041i;
    }

    public float getScale() {
        return this.f440043n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.ipcinvoker.extension.l.c(this.f440039g);
    }
}
