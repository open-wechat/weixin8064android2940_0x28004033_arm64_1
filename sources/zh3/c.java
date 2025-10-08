package zh3;

import android.opengl.EGL14;
import android.opengl.GLES20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f444861d;

    public c(f fVar) {
        this.f444861d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f444861d;
        fVar.getClass();
        m2.j("MicroMsg.Story.GLThread", "initGL", null);
        fVar.f444887d = um0.i.f374260a.k(fVar.f444885b, fVar.f444884a, 0, 0, EGL14.EGL_NO_CONTEXT);
        f0 f0Var = fVar.f444886c;
        if (f0Var != null) {
            m2.j("MicroMsg.Story.StoryImageVideoRender", "initGL", null);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            e0 e0Var = f0Var.f444894e;
            e0Var.f444883d = false;
            b bVar = e0Var.f444881b;
            bVar.getClass();
            m2.j("MicroMsg.Story.FadeImageShader", "comipleAndLinkProgram", null);
            int[] iArr = new int[1];
            int iA = bVar.a(35633, "attribute vec4 a_position;\nattribute vec2 a_texCoords;\nattribute vec2 a_texBgCoords;\nvarying vec2 v_texCoords;\nvarying vec2 v_texBgCoords;\nuniform mat4 uMVPMatrix; \nvoid main()\n{\n  gl_Position = uMVPMatrix * a_position;\n  v_texCoords = a_texCoords;\n  v_texBgCoords = a_texBgCoords;\n}");
            int iA2 = bVar.a(35632, "precision mediump float;\nuniform sampler2D u_Texture;\nuniform sampler2D u_TextureBg;\nvarying vec2 v_texCoords;\nvarying vec2 v_texBgCoords;\nuniform float u_texAlphaRatio;\nuniform vec4 centerPic; // \u6309top bottom left right\u6765\u4f20\nvoid main()\n{\n    vec4 fcolor = vec4(0.0);\n    if (gl_FragCoord.y > centerPic[0] || gl_FragCoord.y < centerPic[1] || \n        gl_FragCoord.x > centerPic[3] || gl_FragCoord.x < centerPic[2]) {\n        // >top <bottom >right <left, \u4e0d\u662f\u4e2d\u95f4\u7684\u56fe\u7247\u533a\u57df\uff0c\u53d6\u80cc\u666f\u8272\n        fcolor = texture2D(u_TextureBg, v_texBgCoords);\n    } else {\n        fcolor = texture2D(u_Texture, v_texCoords);\n    } \n    fcolor.a *= u_texAlphaRatio;\n    gl_FragColor = fcolor;\n}");
            int iGlCreateProgram = GLES20.glCreateProgram();
            if (iGlCreateProgram != 0) {
                GLES20.glAttachShader(iGlCreateProgram, iA);
                GLES20.glAttachShader(iGlCreateProgram, iA2);
                GLES20.glBindAttribLocation(iGlCreateProgram, 0, "a_position");
                GLES20.glBindAttribLocation(iGlCreateProgram, 1, "a_texCoords");
                GLES20.glBindAttribLocation(iGlCreateProgram, 2, "a_texBgCoords");
                GLES20.glLinkProgram(iGlCreateProgram);
                GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                if (iArr[0] == 0) {
                    m2.e("MicroMsg.Story.FadeImageShader", "Error linking program:", null);
                    m2.e("MicroMsg.Story.FadeImageShader", GLES20.glGetProgramInfoLog(iGlCreateProgram), null);
                    GLES20.glDeleteProgram(iGlCreateProgram);
                } else {
                    bVar.f444851h = GLES20.glGetUniformLocation(iGlCreateProgram, "uMVPMatrix");
                    bVar.f444852i = GLES20.glGetUniformLocation(iGlCreateProgram, "u_texAlphaRatio");
                    bVar.f444853j = GLES20.glGetUniformLocation(iGlCreateProgram, "centerPic");
                    bVar.f444849f = GLES20.glGetUniformLocation(iGlCreateProgram, "u_Texture");
                    bVar.f444850g = GLES20.glGetUniformLocation(iGlCreateProgram, "u_TextureBg");
                    bVar.f444817a = iGlCreateProgram;
                }
            }
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            yw4.j jVar = e0Var.f444882c;
            if (jVar != null) {
                jVar.destroy();
            }
            e0Var.f444882c = new yw4.j(a3.f181960a);
            f0Var.c();
            int[] iArr2 = new int[1];
            b0 b0Var = f0Var.f444895f;
            int iA3 = b0Var.a(35633, "attribute vec4 a_position;    \nattribute vec2 a_texCoords; \nvarying vec2 v_texCoords; \nuniform mat4 uMVPMatrix; \nvoid main()                  \n{                            \n   gl_Position = uMVPMatrix * a_position;  \n    v_texCoords = a_texCoords; \n}                            \n");
            int iA4 = b0Var.a(35632, "precision mediump float;\t\t\t\t\t  \nuniform sampler2D u_Texture; \nvarying vec2 v_texCoords; \nvoid main()                                  \n{                                            \n  vec4 fcolor = texture2D(u_Texture, v_texCoords) ;\n  gl_FragColor = fcolor ;\n}                                            \n");
            int iGlCreateProgram2 = GLES20.glCreateProgram();
            if (iGlCreateProgram2 != 0) {
                GLES20.glAttachShader(iGlCreateProgram2, iA3);
                GLES20.glAttachShader(iGlCreateProgram2, iA4);
                GLES20.glBindAttribLocation(iGlCreateProgram2, 0, "a_position");
                GLES20.glBindAttribLocation(iGlCreateProgram2, 1, "a_texCoords");
                GLES20.glLinkProgram(iGlCreateProgram2);
                GLES20.glGetProgramiv(iGlCreateProgram2, 35714, iArr2, 0);
                if (iArr2[0] == 0) {
                    GLES20.glGetProgramInfoLog(iGlCreateProgram2);
                    GLES20.glDeleteProgram(iGlCreateProgram2);
                } else {
                    b0Var.f444859g = GLES20.glGetUniformLocation(iGlCreateProgram2, "uMVPMatrix");
                    b0Var.f444858f = GLES20.glGetUniformLocation(iGlCreateProgram2, "u_Texture");
                    b0Var.f444817a = iGlCreateProgram2;
                }
            }
        }
        m2.j("MicroMsg.Story.GLThread", "initGL succ", null);
    }
}
