.class final LU7/a$b;
.super Lkotlin/coroutines/jvm/internal/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU7/a;->g(LQ7/a;Lexpo/modules/updates/db/UpdatesDatabase;LX7/d;Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:LU7/a;

.field e:I


# direct methods
.method constructor <init>(LU7/a;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU7/a$b;->d:LU7/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lkotlin/coroutines/jvm/internal/d;-><init>(Lo8/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iput-object p1, p0, LU7/a$b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LU7/a$b;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LU7/a$b;->e:I

    .line 9
    .line 10
    iget-object v0, p0, LU7/a$b;->d:LU7/a;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, LU7/a;->g(LQ7/a;Lexpo/modules/updates/db/UpdatesDatabase;LX7/d;Lorg/json/JSONObject;Lo8/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
