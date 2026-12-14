.class public final Le3/w;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le3/w$a;,
        Le3/w$b;
    }
.end annotation


# static fields
.field public static final H:Le3/w$a;


# instance fields
.field private final A:Lorg/json/JSONArray;

.field private final B:Ljava/lang/String;

.field private final C:Ljava/util/List;

.field private final D:Ljava/util/List;

.field private final E:Ljava/util/List;

.field private final F:Ljava/util/List;

.field private final G:Ljava/lang/Long;

.field private final a:Z

.field private final b:Ljava/lang/String;

.field private final c:Z

.field private final d:I

.field private final e:Ljava/util/EnumSet;

.field private final f:Ljava/util/Map;

.field private final g:Z

.field private final h:Le3/o;

.field private final i:Ljava/lang/String;

.field private final j:Ljava/lang/String;

.field private final k:Z

.field private final l:Z

.field private final m:Lorg/json/JSONArray;

.field private final n:Ljava/lang/String;

.field private final o:Z

.field private final p:Z

.field private final q:Ljava/lang/String;

.field private final r:Ljava/lang/String;

.field private final s:Ljava/lang/String;

.field private final t:Lorg/json/JSONArray;

.field private final u:Lorg/json/JSONArray;

.field private final v:Ljava/util/Map;

.field private final w:Lorg/json/JSONArray;

.field private final x:Lorg/json/JSONArray;

.field private final y:Lorg/json/JSONArray;

.field private final z:Lorg/json/JSONArray;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Le3/w$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Le3/w$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Le3/w;->H:Le3/w$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ZLjava/lang/String;ZILjava/util/EnumSet;Ljava/util/Map;ZLe3/o;Ljava/lang/String;Ljava/lang/String;ZZLorg/json/JSONArray;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONArray;Lorg/json/JSONArray;Ljava/util/Map;Lorg/json/JSONArray;Lorg/json/JSONArray;Lorg/json/JSONArray;Lorg/json/JSONArray;Lorg/json/JSONArray;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)V
    .locals 2

    move-object/from16 v0, p14

    const-string v1, "nuxContent"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "smartLoginOptions"

    invoke-static {p5, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "dialogConfigurations"

    invoke-static {p6, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "errorClassification"

    invoke-static {p8, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "smartLoginBookmarkIconURL"

    invoke-static {p9, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "smartLoginMenuIconURL"

    invoke-static {p10, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "sdkUpdateMessage"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, Le3/w;->a:Z

    .line 3
    iput-object p2, p0, Le3/w;->b:Ljava/lang/String;

    .line 4
    iput-boolean p3, p0, Le3/w;->c:Z

    .line 5
    iput p4, p0, Le3/w;->d:I

    .line 6
    iput-object p5, p0, Le3/w;->e:Ljava/util/EnumSet;

    .line 7
    iput-object p6, p0, Le3/w;->f:Ljava/util/Map;

    .line 8
    iput-boolean p7, p0, Le3/w;->g:Z

    .line 9
    iput-object p8, p0, Le3/w;->h:Le3/o;

    .line 10
    iput-object p9, p0, Le3/w;->i:Ljava/lang/String;

    .line 11
    iput-object p10, p0, Le3/w;->j:Ljava/lang/String;

    .line 12
    iput-boolean p11, p0, Le3/w;->k:Z

    .line 13
    iput-boolean p12, p0, Le3/w;->l:Z

    move-object p1, p13

    .line 14
    iput-object p1, p0, Le3/w;->m:Lorg/json/JSONArray;

    .line 15
    iput-object v0, p0, Le3/w;->n:Ljava/lang/String;

    move/from16 p1, p15

    .line 16
    iput-boolean p1, p0, Le3/w;->o:Z

    move/from16 p1, p16

    .line 17
    iput-boolean p1, p0, Le3/w;->p:Z

    move-object/from16 p1, p17

    .line 18
    iput-object p1, p0, Le3/w;->q:Ljava/lang/String;

    move-object/from16 p1, p18

    .line 19
    iput-object p1, p0, Le3/w;->r:Ljava/lang/String;

    move-object/from16 p1, p19

    .line 20
    iput-object p1, p0, Le3/w;->s:Ljava/lang/String;

    move-object/from16 p1, p20

    .line 21
    iput-object p1, p0, Le3/w;->t:Lorg/json/JSONArray;

    move-object/from16 p1, p21

    .line 22
    iput-object p1, p0, Le3/w;->u:Lorg/json/JSONArray;

    move-object/from16 p1, p22

    .line 23
    iput-object p1, p0, Le3/w;->v:Ljava/util/Map;

    move-object/from16 p1, p23

    .line 24
    iput-object p1, p0, Le3/w;->w:Lorg/json/JSONArray;

    move-object/from16 p1, p24

    .line 25
    iput-object p1, p0, Le3/w;->x:Lorg/json/JSONArray;

    move-object/from16 p1, p25

    .line 26
    iput-object p1, p0, Le3/w;->y:Lorg/json/JSONArray;

    move-object/from16 p1, p26

    .line 27
    iput-object p1, p0, Le3/w;->z:Lorg/json/JSONArray;

    move-object/from16 p1, p27

    .line 28
    iput-object p1, p0, Le3/w;->A:Lorg/json/JSONArray;

    move-object/from16 p1, p28

    .line 29
    iput-object p1, p0, Le3/w;->B:Ljava/lang/String;

    move-object/from16 p1, p29

    .line 30
    iput-object p1, p0, Le3/w;->C:Ljava/util/List;

    move-object/from16 p1, p30

    .line 31
    iput-object p1, p0, Le3/w;->D:Ljava/util/List;

    move-object/from16 p1, p31

    .line 32
    iput-object p1, p0, Le3/w;->E:Ljava/util/List;

    move-object/from16 p1, p32

    .line 33
    iput-object p1, p0, Le3/w;->F:Ljava/util/List;

    move-object/from16 p1, p33

    .line 34
    iput-object p1, p0, Le3/w;->G:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public final A()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->B:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final B()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le3/w;->a:Z

    .line 2
    .line 3
    return p0
.end method

.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le3/w;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public final b()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->A:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->w:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le3/w;->l:Z

    .line 2
    .line 3
    return p0
.end method

.method public final e()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->C:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->G:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->f:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h()Le3/o;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->h:Le3/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->m:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final j()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le3/w;->k:Z

    .line 2
    .line 3
    return p0
.end method

.method public final k()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->u:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final m()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le3/w;->c:Z

    .line 2
    .line 3
    return p0
.end method

.method public final n()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->E:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final o()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->t:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->D:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final r()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->x:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final s()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->s:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->z:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final u()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final v()Lorg/json/JSONArray;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->y:Lorg/json/JSONArray;

    .line 2
    .line 3
    return-object p0
.end method

.method public final w()I
    .locals 0

    .line 1
    iget p0, p0, Le3/w;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public final x()Ljava/util/EnumSet;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->e:Ljava/util/EnumSet;

    .line 2
    .line 3
    return-object p0
.end method

.method public final y()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->r:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Le3/w;->F:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
