.class final LV7/u$a$a;
.super Lkotlin/coroutines/jvm/internal/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV7/u$a;->c(Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/w$c;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;

.field final synthetic e:LV7/u$a;

.field f:I


# direct methods
.method constructor <init>(LV7/u$a;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV7/u$a$a;->e:LV7/u$a;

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
    .locals 10

    .line 1
    iput-object p1, p0, LV7/u$a$a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LV7/u$a$a;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LV7/u$a$a;->f:I

    .line 9
    .line 10
    iget-object v0, p0, LV7/u$a$a;->e:LV7/u$a;

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    move-object v9, p0

    .line 21
    invoke-static/range {v0 .. v9}, LV7/u$a;->b(LV7/u$a;Landroid/content/Context;Lexpo/modules/updates/d;LW7/g;Lexpo/modules/updates/db/UpdatesDatabase;La8/h;Ljava/io/File;LQ7/d;LV7/w$c;Lo8/c;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
