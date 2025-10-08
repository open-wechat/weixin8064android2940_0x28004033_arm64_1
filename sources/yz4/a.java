package yz4;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f440716d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context context = (Context) obj;
        o.g(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        SnsMethodCalculate.markStartTimeMs("ImageView", "com.tencent.mm.plugin.sns.ad.dsl.DSLComponentsKt");
        ImageView imageView = new ImageView(frameLayout.getContext());
        frameLayout.addView(imageView);
        imageView.setId(R.id.thp);
        SnsMethodCalculate.markStartTimeMs("setLayout_width", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        if (imageView.getLayoutParams() == null) {
            er3.a.l();
            imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = -1;
            imageView.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setLayout_width", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        SnsMethodCalculate.markStartTimeMs("setLayout_height", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        if (imageView.getLayoutParams() == null) {
            er3.a.l();
            imageView.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
        } else {
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            layoutParams2.height = -1;
            imageView.setLayoutParams(layoutParams2);
        }
        SnsMethodCalculate.markEndTimeMs("setLayout_height", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        SnsMethodCalculate.markEndTimeMs("ImageView", "com.tencent.mm.plugin.sns.ad.dsl.DSLComponentsKt");
        SnsMethodCalculate.markStartTimeMs("FrameLayout", "com.tencent.mm.plugin.sns.ad.dsl.DSLComponentsKt");
        FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
        frameLayout.addView(frameLayout2);
        frameLayout2.setId(R.id.thq);
        SnsMethodCalculate.markStartTimeMs("setLayout_width", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        if (frameLayout2.getLayoutParams() == null) {
            er3.a.l();
            frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        } else {
            ViewGroup.LayoutParams layoutParams3 = frameLayout2.getLayoutParams();
            layoutParams3.width = -1;
            frameLayout2.setLayoutParams(layoutParams3);
        }
        SnsMethodCalculate.markEndTimeMs("setLayout_width", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        SnsMethodCalculate.markStartTimeMs("setLayout_height", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        if (frameLayout2.getLayoutParams() == null) {
            er3.a.l();
            frameLayout2.setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -1));
        } else {
            ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
            layoutParams4.height = -1;
            frameLayout2.setLayoutParams(layoutParams4);
        }
        SnsMethodCalculate.markEndTimeMs("setLayout_height", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
        SnsMethodCalculate.markEndTimeMs("FrameLayout", "com.tencent.mm.plugin.sns.ad.dsl.DSLComponentsKt");
        return frameLayout;
    }
}
