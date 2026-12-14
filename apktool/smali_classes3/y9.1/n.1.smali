.class public final Ly9/n;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LB9/n;

.field private final b:LL8/H;

.field private final c:Ly9/o;

.field private final d:Ly9/j;

.field private final e:Ly9/e;

.field private final f:LL8/O;

.field private final g:Ly9/B;

.field private final h:Ly9/w;

.field private final i:LT8/c;

.field private final j:Ly9/x;

.field private final k:Ljava/lang/Iterable;

.field private final l:LL8/M;

.field private final m:Ly9/m;

.field private final n:LN8/a;

.field private final o:LN8/c;

.field private final p:Lm9/g;

.field private final q:LD9/p;

.field private final r:Lu9/a;

.field private final s:Ljava/util/List;

.field private final t:Ly9/v;

.field private final u:Ly9/l;


# direct methods
.method public constructor <init>(LB9/n;LL8/H;Ly9/o;Ly9/j;Ly9/e;LL8/O;Ly9/B;Ly9/w;LT8/c;Ly9/x;Ljava/lang/Iterable;LL8/M;Ly9/m;LN8/a;LN8/c;Lm9/g;LD9/p;Lu9/a;Ljava/util/List;Ly9/v;)V
    .locals 16

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    const-string v0, "storageManager"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleDescriptor"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "classDataFinder"

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationAndConstantLoader"

    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packageFragmentProvider"

    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "localClassifierTypeSettings"

    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    invoke-static {v8, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupTracker"

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flexibleTypeDeserializer"

    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fictitiousClassDescriptorFactories"

    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notFoundClasses"

    invoke-static {v12, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contractDeserializer"

    invoke-static {v13, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "additionalClassPartsProvider"

    invoke-static {v14, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "platformDependentDeclarationFilter"

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extensionRegistryLite"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeChecker"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "samConversionResolver"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeAttributeTranslators"

    move-object/from16 v15, p19

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enumEntriesDeserializationSupport"

    move-object/from16 v15, p20

    invoke-static {v15, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    .line 2
    iput-object v1, v0, Ly9/n;->a:LB9/n;

    .line 3
    iput-object v2, v0, Ly9/n;->b:LL8/H;

    .line 4
    iput-object v3, v0, Ly9/n;->c:Ly9/o;

    .line 5
    iput-object v4, v0, Ly9/n;->d:Ly9/j;

    .line 6
    iput-object v5, v0, Ly9/n;->e:Ly9/e;

    .line 7
    iput-object v6, v0, Ly9/n;->f:LL8/O;

    .line 8
    iput-object v7, v0, Ly9/n;->g:Ly9/B;

    .line 9
    iput-object v8, v0, Ly9/n;->h:Ly9/w;

    .line 10
    iput-object v9, v0, Ly9/n;->i:LT8/c;

    .line 11
    iput-object v10, v0, Ly9/n;->j:Ly9/x;

    .line 12
    iput-object v11, v0, Ly9/n;->k:Ljava/lang/Iterable;

    .line 13
    iput-object v12, v0, Ly9/n;->l:LL8/M;

    .line 14
    iput-object v13, v0, Ly9/n;->m:Ly9/m;

    .line 15
    iput-object v14, v0, Ly9/n;->n:LN8/a;

    move-object/from16 v1, p15

    .line 16
    iput-object v1, v0, Ly9/n;->o:LN8/c;

    move-object/from16 v1, p16

    .line 17
    iput-object v1, v0, Ly9/n;->p:Lm9/g;

    move-object/from16 v1, p17

    .line 18
    iput-object v1, v0, Ly9/n;->q:LD9/p;

    move-object/from16 v1, p18

    .line 19
    iput-object v1, v0, Ly9/n;->r:Lu9/a;

    move-object/from16 v1, p19

    .line 20
    iput-object v1, v0, Ly9/n;->s:Ljava/util/List;

    .line 21
    iput-object v15, v0, Ly9/n;->t:Ly9/v;

    .line 22
    new-instance v1, Ly9/l;

    invoke-direct {v1, v0}, Ly9/l;-><init>(Ly9/n;)V

    iput-object v1, v0, Ly9/n;->u:Ly9/l;

    return-void
.end method

.method public synthetic constructor <init>(LB9/n;LL8/H;Ly9/o;Ly9/j;Ly9/e;LL8/O;Ly9/B;Ly9/w;LT8/c;Ly9/x;Ljava/lang/Iterable;LL8/M;Ly9/m;LN8/a;LN8/c;Lm9/g;LD9/p;Lu9/a;Ljava/util/List;Ly9/v;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 23

    move/from16 v0, p21

    and-int/lit16 v1, v0, 0x2000

    if-eqz v1, :cond_0

    .line 23
    sget-object v1, LN8/a$a;->a:LN8/a$a;

    move-object/from16 v16, v1

    goto :goto_0

    :cond_0
    move-object/from16 v16, p14

    :goto_0
    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_1

    .line 24
    sget-object v1, LN8/c$a;->a:LN8/c$a;

    move-object/from16 v17, v1

    goto :goto_1

    :cond_1
    move-object/from16 v17, p15

    :goto_1
    const/high16 v1, 0x10000

    and-int/2addr v1, v0

    if-eqz v1, :cond_2

    .line 25
    sget-object v1, LD9/p;->b:LD9/p$a;

    invoke-virtual {v1}, LD9/p$a;->a()LD9/q;

    move-result-object v1

    move-object/from16 v19, v1

    goto :goto_2

    :cond_2
    move-object/from16 v19, p17

    :goto_2
    const/high16 v1, 0x40000

    and-int/2addr v1, v0

    if-eqz v1, :cond_3

    .line 26
    sget-object v1, LC9/x;->a:LC9/x;

    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    move-object/from16 v21, v1

    goto :goto_3

    :cond_3
    move-object/from16 v21, p19

    :goto_3
    const/high16 v1, 0x80000

    and-int/2addr v0, v1

    if-eqz v0, :cond_4

    .line 27
    sget-object v0, Ly9/v$a;->a:Ly9/v$a;

    move-object/from16 v22, v0

    :goto_4
    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v13, p11

    move-object/from16 v14, p12

    move-object/from16 v15, p13

    move-object/from16 v18, p16

    move-object/from16 v20, p18

    goto :goto_5

    :cond_4
    move-object/from16 v22, p20

    goto :goto_4

    .line 28
    :goto_5
    invoke-direct/range {v2 .. v22}, Ly9/n;-><init>(LB9/n;LL8/H;Ly9/o;Ly9/j;Ly9/e;LL8/O;Ly9/B;Ly9/w;LT8/c;Ly9/x;Ljava/lang/Iterable;LL8/M;Ly9/m;LN8/a;LN8/c;Lm9/g;LD9/p;Lu9/a;Ljava/util/List;Ly9/v;)V

    return-void
.end method


# virtual methods
.method public final a(LL8/N;Lh9/d;Lh9/h;Lh9/i;Lh9/a;LA9/s;)Ly9/p;
    .locals 11

    .line 1
    const-string v0, "descriptor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "typeTable"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "versionRequirementTable"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "metadataVersion"

    .line 22
    .line 23
    move-object/from16 v7, p5

    .line 24
    .line 25
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, Ly9/p;

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    move-object v2, p0

    .line 36
    move-object v4, p1

    .line 37
    move-object v3, p2

    .line 38
    move-object v5, p3

    .line 39
    move-object v6, p4

    .line 40
    move-object/from16 v8, p6

    .line 41
    .line 42
    invoke-direct/range {v1 .. v10}, Ly9/p;-><init>(Ly9/n;Lh9/d;LL8/m;Lh9/h;Lh9/i;Lh9/a;LA9/s;Ly9/X;Ljava/util/List;)V

    .line 43
    .line 44
    .line 45
    return-object v1
.end method

.method public final b(Lk9/b;)LL8/e;
    .locals 2

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ly9/n;->u:Ly9/l;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-static {p0, p1, v0, v1, v0}, Ly9/l;->f(Ly9/l;Lk9/b;Ly9/i;ILjava/lang/Object;)LL8/e;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final c()LN8/a;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->n:LN8/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Ly9/e;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->e:Ly9/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ly9/j;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->d:Ly9/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ly9/l;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->u:Ly9/l;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ly9/o;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->c:Ly9/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Ly9/m;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->m:Ly9/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()Ly9/v;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->t:Ly9/v;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()Ly9/w;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->h:Ly9/w;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k()Lm9/g;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->p:Lm9/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l()Ljava/lang/Iterable;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->k:Ljava/lang/Iterable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m()Ly9/x;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->j:Ly9/x;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n()LD9/p;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->q:LD9/p;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()Ly9/B;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->g:Ly9/B;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()LT8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->i:LT8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q()LL8/H;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->b:LL8/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r()LL8/M;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->l:LL8/M;

    .line 2
    .line 3
    return-object p0
.end method

.method public final s()LL8/O;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->f:LL8/O;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t()LN8/c;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->o:LN8/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final u()LB9/n;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->a:LB9/n;

    .line 2
    .line 3
    return-object p0
.end method

.method public final v()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/n;->s:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
