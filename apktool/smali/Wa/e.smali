.class public LWa/e;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWa/e$a;,
        LWa/e$b;,
        LWa/e$c;
    }
.end annotation


# static fields
.field public static final A:LWa/e;

.field public static final B:LWa/e;

.field public static final C:LWa/e;

.field public static final D:LWa/e;

.field public static final E:LWa/e;

.field public static final F:LWa/e;

.field public static final G:LWa/e;

.field public static final H:LWa/e;

.field public static final I:LWa/e;

.field public static final J:LWa/e;

.field public static final K:LWa/e;

.field public static final L:LWa/e;

.field public static final M:LWa/e;

.field private static final N:Ljava/util/Map;

.field public static final d:LWa/e;

.field public static final e:LWa/e;

.field public static final f:LWa/e;

.field public static final g:LWa/e;

.field public static final h:LWa/e;

.field public static final i:LWa/e;

.field public static final j:LWa/e;

.field public static final k:LWa/e;

.field public static final l:LWa/e;

.field public static final m:LWa/e;

.field public static final n:LWa/e;

.field public static final o:LWa/e;

.field public static final p:LWa/e;

.field public static final q:LWa/e;

.field public static final r:LWa/e;

.field public static final s:LWa/e;

.field public static final t:LWa/e;

.field public static final u:LWa/e;

.field public static final v:LWa/e;

.field public static final w:LWa/e;

.field public static final x:LWa/e;

.field public static final y:LWa/e;

.field public static final z:LWa/e;


# instance fields
.field private final a:Ljava/lang/Integer;

.field private final b:Ljava/lang/String;

.field private final c:LWa/c;


# direct methods
.method static constructor <clinit>()V
    .locals 46

    .line 1
    new-instance v1, LWa/e;

    const v0, 0x10101

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v2, LWa/e$b;

    const/16 v8, 0x21

    const/16 v9, 0x42

    const/4 v3, 0x1

    const/16 v4, 0x10

    const/16 v5, 0x10

    const/16 v6, 0x16

    const/4 v7, 0x6

    invoke-direct/range {v2 .. v9}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v3, "sha2-128f-robust"

    invoke-direct {v1, v0, v3, v2}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->d:LWa/e;

    new-instance v2, LWa/e;

    const v0, 0x10102

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, LWa/e$b;

    const/16 v9, 0xe

    const/16 v10, 0x3f

    const/4 v4, 0x1

    const/16 v6, 0x10

    const/4 v7, 0x7

    const/16 v8, 0xc

    invoke-direct/range {v3 .. v10}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v4, "sha2-128s-robust"

    invoke-direct {v2, v0, v4, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v2, LWa/e;->e:LWa/e;

    new-instance v3, LWa/e;

    const v0, 0x10103

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v4, LWa/e$b;

    const/16 v10, 0x21

    const/16 v11, 0x42

    const/4 v5, 0x1

    const/16 v6, 0x18

    const/16 v7, 0x10

    const/16 v8, 0x16

    const/16 v9, 0x8

    invoke-direct/range {v4 .. v11}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v5, "sha2-192f-robust"

    invoke-direct {v3, v0, v5, v4}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v3, LWa/e;->f:LWa/e;

    new-instance v4, LWa/e;

    const v0, 0x10104

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v5, LWa/e$b;

    const/16 v11, 0x11

    const/16 v12, 0x3f

    const/4 v6, 0x1

    const/16 v7, 0x18

    const/16 v8, 0x10

    const/4 v9, 0x7

    const/16 v10, 0xe

    invoke-direct/range {v5 .. v12}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v6, "sha2-192s-robust"

    invoke-direct {v4, v0, v6, v5}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v4, LWa/e;->g:LWa/e;

    new-instance v5, LWa/e;

    const v0, 0x10105

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v6, LWa/e$b;

    const/16 v12, 0x23

    const/16 v13, 0x44

    const/4 v7, 0x1

    const/16 v8, 0x20

    const/16 v9, 0x10

    const/16 v10, 0x11

    const/16 v11, 0x9

    invoke-direct/range {v6 .. v13}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v7, "sha2-256f-robust"

    invoke-direct {v5, v0, v7, v6}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v5, LWa/e;->h:LWa/e;

    new-instance v6, LWa/e;

    const v0, 0x10106

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v7, LWa/e$b;

    const/16 v13, 0x16

    const/16 v14, 0x40

    const/4 v8, 0x1

    const/16 v9, 0x20

    const/16 v10, 0x10

    const/16 v11, 0x8

    const/16 v12, 0xe

    invoke-direct/range {v7 .. v14}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v8, "sha2-256s-robust"

    invoke-direct {v6, v0, v8, v7}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v6, LWa/e;->i:LWa/e;

    new-instance v7, LWa/e;

    const v0, 0x10201

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v8, LWa/e$b;

    const/16 v14, 0x21

    const/16 v15, 0x42

    const/4 v9, 0x0

    const/16 v11, 0x10

    const/16 v12, 0x16

    const/4 v13, 0x6

    invoke-direct/range {v8 .. v15}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v9, "sha2-128f"

    invoke-direct {v7, v0, v9, v8}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v7, LWa/e;->j:LWa/e;

    new-instance v8, LWa/e;

    const v0, 0x10202

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v9, LWa/e$b;

    const/16 v15, 0xe

    const/16 v16, 0x3f

    const/4 v10, 0x0

    const/16 v12, 0x10

    const/4 v13, 0x7

    const/16 v14, 0xc

    invoke-direct/range {v9 .. v16}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v10, "sha2-128s"

    invoke-direct {v8, v0, v10, v9}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v8, LWa/e;->k:LWa/e;

    new-instance v9, LWa/e;

    const v0, 0x10203

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v10, LWa/e$b;

    const/16 v16, 0x21

    const/16 v17, 0x42

    const/4 v11, 0x0

    const/16 v12, 0x18

    const/16 v13, 0x10

    const/16 v14, 0x16

    const/16 v15, 0x8

    invoke-direct/range {v10 .. v17}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v11, "sha2-192f"

    invoke-direct {v9, v0, v11, v10}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v9, LWa/e;->l:LWa/e;

    new-instance v10, LWa/e;

    const v0, 0x10204

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v11, LWa/e$b;

    const/16 v17, 0x11

    const/16 v18, 0x3f

    const/4 v12, 0x0

    const/16 v13, 0x18

    const/16 v14, 0x10

    const/4 v15, 0x7

    const/16 v16, 0xe

    invoke-direct/range {v11 .. v18}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v12, "sha2-192s"

    invoke-direct {v10, v0, v12, v11}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v10, LWa/e;->m:LWa/e;

    new-instance v11, LWa/e;

    const v0, 0x10205

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v12, LWa/e$b;

    const/16 v18, 0x23

    const/16 v19, 0x44

    const/4 v13, 0x0

    const/16 v14, 0x20

    const/16 v15, 0x10

    const/16 v16, 0x11

    const/16 v17, 0x9

    invoke-direct/range {v12 .. v19}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v13, "sha2-256f"

    invoke-direct {v11, v0, v13, v12}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v11, LWa/e;->n:LWa/e;

    new-instance v12, LWa/e;

    const v0, 0x10206

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v13, LWa/e$b;

    const/16 v19, 0x16

    const/16 v20, 0x40

    const/4 v14, 0x0

    const/16 v15, 0x20

    const/16 v16, 0x10

    const/16 v17, 0x8

    const/16 v18, 0xe

    invoke-direct/range {v13 .. v20}, LWa/e$b;-><init>(ZIIIIII)V

    const-string v14, "sha2-256s"

    invoke-direct {v12, v0, v14, v13}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v12, LWa/e;->o:LWa/e;

    new-instance v13, LWa/e;

    const v0, 0x20101

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v14, LWa/e$c;

    const/16 v20, 0x21

    const/16 v21, 0x42

    const/4 v15, 0x1

    const/16 v17, 0x10

    const/16 v18, 0x16

    const/16 v19, 0x6

    invoke-direct/range {v14 .. v21}, LWa/e$c;-><init>(ZIIIIII)V

    const-string v15, "shake-128f-robust"

    invoke-direct {v13, v0, v15, v14}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v13, LWa/e;->p:LWa/e;

    new-instance v14, LWa/e;

    const v0, 0x20102

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v15, LWa/e$c;

    const/16 v21, 0xe

    const/16 v22, 0x3f

    const/16 v16, 0x1

    const/16 v18, 0x10

    const/16 v19, 0x7

    const/16 v20, 0xc

    invoke-direct/range {v15 .. v22}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v16, v1

    const-string v1, "shake-128s-robust"

    invoke-direct {v14, v0, v1, v15}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v14, LWa/e;->q:LWa/e;

    new-instance v15, LWa/e;

    const v0, 0x20103

    invoke-static {v0}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v17, LWa/e$c;

    const/16 v23, 0x21

    const/16 v24, 0x42

    const/16 v18, 0x1

    const/16 v19, 0x18

    const/16 v20, 0x10

    const/16 v21, 0x16

    const/16 v22, 0x8

    invoke-direct/range {v17 .. v24}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v1, v17

    move-object/from16 v17, v2

    const-string v2, "shake-192f-robust"

    invoke-direct {v15, v0, v2, v1}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v15, LWa/e;->r:LWa/e;

    new-instance v0, LWa/e;

    const v1, 0x20104

    invoke-static {v1}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v18, LWa/e$c;

    const/16 v24, 0x11

    const/16 v25, 0x3f

    const/16 v19, 0x1

    const/16 v20, 0x18

    const/16 v21, 0x10

    const/16 v22, 0x7

    const/16 v23, 0xe

    invoke-direct/range {v18 .. v25}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v2, v18

    move-object/from16 v18, v3

    const-string v3, "shake-192s-robust"

    invoke-direct {v0, v1, v3, v2}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->s:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x20105

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v19, LWa/e$c;

    const/16 v25, 0x23

    const/16 v26, 0x44

    const/16 v20, 0x1

    const/16 v21, 0x20

    const/16 v22, 0x10

    const/16 v23, 0x11

    const/16 v24, 0x9

    invoke-direct/range {v19 .. v26}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v19

    move-object/from16 v19, v0

    const-string v0, "shake-256f-robust"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->t:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x20106

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v20, LWa/e$c;

    const/16 v26, 0x16

    const/16 v27, 0x40

    const/16 v21, 0x1

    const/16 v22, 0x20

    const/16 v23, 0x10

    const/16 v24, 0x8

    const/16 v25, 0xe

    invoke-direct/range {v20 .. v27}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v20

    move-object/from16 v20, v1

    const-string v1, "shake-256s-robust"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->u:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x20201

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v21, LWa/e$c;

    const/16 v27, 0x21

    const/16 v28, 0x42

    const/16 v22, 0x0

    const/16 v24, 0x10

    const/16 v25, 0x16

    const/16 v26, 0x6

    invoke-direct/range {v21 .. v28}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v21

    move-object/from16 v21, v0

    const-string v0, "shake-128f"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->v:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x20202

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v22, LWa/e$c;

    const/16 v28, 0xe

    const/16 v29, 0x3f

    const/16 v23, 0x0

    const/16 v25, 0x10

    const/16 v26, 0x7

    const/16 v27, 0xc

    invoke-direct/range {v22 .. v29}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v22

    move-object/from16 v22, v1

    const-string v1, "shake-128s"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->w:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x20203

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v23, LWa/e$c;

    const/16 v29, 0x21

    const/16 v30, 0x42

    const/16 v24, 0x0

    const/16 v25, 0x18

    const/16 v26, 0x10

    const/16 v27, 0x16

    const/16 v28, 0x8

    invoke-direct/range {v23 .. v30}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v23

    move-object/from16 v23, v0

    const-string v0, "shake-192f"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->x:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x20204

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v24, LWa/e$c;

    const/16 v30, 0x11

    const/16 v31, 0x3f

    const/16 v25, 0x0

    const/16 v26, 0x18

    const/16 v27, 0x10

    const/16 v28, 0x7

    const/16 v29, 0xe

    invoke-direct/range {v24 .. v31}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v24

    move-object/from16 v24, v1

    const-string v1, "shake-192s"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->y:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x20205

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v25, LWa/e$c;

    const/16 v31, 0x23

    const/16 v32, 0x44

    const/16 v26, 0x0

    const/16 v27, 0x20

    const/16 v28, 0x10

    const/16 v29, 0x11

    const/16 v30, 0x9

    invoke-direct/range {v25 .. v32}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v25

    move-object/from16 v25, v0

    const-string v0, "shake-256f"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->z:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x20206

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v26, LWa/e$c;

    const/16 v32, 0x16

    const/16 v33, 0x40

    const/16 v27, 0x0

    const/16 v28, 0x20

    const/16 v29, 0x10

    const/16 v30, 0x8

    const/16 v31, 0xe

    invoke-direct/range {v26 .. v33}, LWa/e$c;-><init>(ZIIIIII)V

    move-object/from16 v3, v26

    move-object/from16 v26, v1

    const-string v1, "shake-256s"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->A:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x30101

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v27, LWa/e$a;

    const/16 v33, 0x21

    const/16 v34, 0x42

    const/16 v28, 0x1

    const/16 v30, 0x10

    const/16 v31, 0x16

    const/16 v32, 0x6

    invoke-direct/range {v27 .. v34}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v27

    move-object/from16 v27, v0

    const-string v0, "haraka-128f-robust"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->B:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x30102

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v28, LWa/e$a;

    const/16 v34, 0xe

    const/16 v35, 0x3f

    const/16 v29, 0x1

    const/16 v31, 0x10

    const/16 v32, 0x7

    const/16 v33, 0xc

    invoke-direct/range {v28 .. v35}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v28

    move-object/from16 v28, v1

    const-string v1, "haraka-128s-robust"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->C:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x30103

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v29, LWa/e$a;

    const/16 v35, 0x21

    const/16 v36, 0x42

    const/16 v30, 0x1

    const/16 v31, 0x18

    const/16 v32, 0x10

    const/16 v33, 0x16

    const/16 v34, 0x8

    invoke-direct/range {v29 .. v36}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v29

    move-object/from16 v29, v0

    const-string v0, "haraka-192f-robust"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->D:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x30104

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v30, LWa/e$a;

    const/16 v36, 0x11

    const/16 v37, 0x3f

    const/16 v31, 0x1

    const/16 v32, 0x18

    const/16 v33, 0x10

    const/16 v34, 0x7

    const/16 v35, 0xe

    invoke-direct/range {v30 .. v37}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v30

    move-object/from16 v30, v1

    const-string v1, "haraka-192s-robust"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->E:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x30105

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v31, LWa/e$a;

    const/16 v37, 0x23

    const/16 v38, 0x44

    const/16 v32, 0x1

    const/16 v33, 0x20

    const/16 v34, 0x10

    const/16 v35, 0x11

    const/16 v36, 0x9

    invoke-direct/range {v31 .. v38}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v31

    move-object/from16 v31, v0

    const-string v0, "haraka-256f-robust"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->F:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x30106

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v32, LWa/e$a;

    const/16 v38, 0x16

    const/16 v39, 0x40

    const/16 v33, 0x1

    const/16 v34, 0x20

    const/16 v35, 0x10

    const/16 v36, 0x8

    const/16 v37, 0xe

    invoke-direct/range {v32 .. v39}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v32

    move-object/from16 v32, v1

    const-string v1, "haraka-256s-robust"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->G:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x30201

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v33, LWa/e$a;

    const/16 v39, 0x21

    const/16 v40, 0x42

    const/16 v34, 0x0

    const/16 v36, 0x10

    const/16 v37, 0x16

    const/16 v38, 0x6

    invoke-direct/range {v33 .. v40}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v33

    move-object/from16 v33, v0

    const-string v0, "haraka-128f-simple"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->H:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x30202

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v34, LWa/e$a;

    const/16 v40, 0xe

    const/16 v41, 0x3f

    const/16 v35, 0x0

    const/16 v37, 0x10

    const/16 v38, 0x7

    const/16 v39, 0xc

    invoke-direct/range {v34 .. v41}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v34

    move-object/from16 v34, v1

    const-string v1, "haraka-128s-simple"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->I:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x30203

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v35, LWa/e$a;

    const/16 v41, 0x21

    const/16 v42, 0x42

    const/16 v36, 0x0

    const/16 v37, 0x18

    const/16 v38, 0x10

    const/16 v39, 0x16

    const/16 v40, 0x8

    invoke-direct/range {v35 .. v42}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v35

    move-object/from16 v35, v0

    const-string v0, "haraka-192f-simple"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->J:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x30204

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v36, LWa/e$a;

    const/16 v42, 0x11

    const/16 v43, 0x3f

    const/16 v37, 0x0

    const/16 v38, 0x18

    const/16 v39, 0x10

    const/16 v40, 0x7

    const/16 v41, 0xe

    invoke-direct/range {v36 .. v43}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v36

    move-object/from16 v36, v1

    const-string v1, "haraka-192s-simple"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->K:LWa/e;

    new-instance v1, LWa/e;

    const v2, 0x30205

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v37, LWa/e$a;

    const/16 v43, 0x23

    const/16 v44, 0x44

    const/16 v38, 0x0

    const/16 v39, 0x20

    const/16 v40, 0x10

    const/16 v41, 0x11

    const/16 v42, 0x9

    invoke-direct/range {v37 .. v44}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v37

    move-object/from16 v37, v0

    const-string v0, "haraka-256f-simple"

    invoke-direct {v1, v2, v0, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v1, LWa/e;->L:LWa/e;

    new-instance v0, LWa/e;

    const v2, 0x30206

    invoke-static {v2}, Lub/e;->b(I)Ljava/lang/Integer;

    move-result-object v2

    new-instance v38, LWa/e$a;

    const/16 v44, 0x16

    const/16 v45, 0x40

    const/16 v39, 0x0

    const/16 v40, 0x20

    const/16 v41, 0x10

    const/16 v42, 0x8

    const/16 v43, 0xe

    invoke-direct/range {v38 .. v45}, LWa/e$a;-><init>(ZIIIIII)V

    move-object/from16 v3, v38

    move-object/from16 v38, v1

    const-string v1, "haraka-256s-simple"

    invoke-direct {v0, v2, v1, v3}, LWa/e;-><init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V

    sput-object v0, LWa/e;->M:LWa/e;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    sput-object v1, LWa/e;->N:Ljava/util/Map;

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    move-object/from16 v3, v18

    move-object/from16 v16, v19

    move-object/from16 v17, v20

    move-object/from16 v18, v21

    move-object/from16 v19, v22

    move-object/from16 v20, v23

    move-object/from16 v21, v24

    move-object/from16 v22, v25

    move-object/from16 v23, v26

    move-object/from16 v24, v27

    move-object/from16 v25, v28

    move-object/from16 v26, v29

    move-object/from16 v27, v30

    move-object/from16 v28, v31

    move-object/from16 v29, v32

    move-object/from16 v30, v33

    move-object/from16 v31, v34

    move-object/from16 v32, v35

    move-object/from16 v33, v36

    move-object/from16 v34, v37

    move-object/from16 v35, v38

    move-object/from16 v36, v0

    filled-new-array/range {v1 .. v36}, [LWa/e;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    const/16 v2, 0x24

    if-ge v1, v2, :cond_0

    aget-object v2, v0, v1

    sget-object v3, LWa/e;->N:Ljava/util/Map;

    invoke-virtual {v2}, LWa/e;->a()Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method private constructor <init>(Ljava/lang/Integer;Ljava/lang/String;LWa/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LWa/e;->a:Ljava/lang/Integer;

    .line 5
    .line 6
    iput-object p2, p0, LWa/e;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LWa/e;->c:LWa/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, LWa/e;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method b()I
    .locals 0

    .line 1
    iget-object p0, p0, LWa/e;->c:LWa/c;

    .line 2
    .line 3
    invoke-interface {p0}, LWa/c;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LWa/e;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
