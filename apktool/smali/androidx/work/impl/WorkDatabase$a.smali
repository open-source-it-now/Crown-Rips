.class Landroidx/work/impl/WorkDatabase$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lu0/h$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/WorkDatabase;->D(Landroid/content/Context;Ljava/util/concurrent/Executor;Z)Landroidx/work/impl/WorkDatabase;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/work/impl/WorkDatabase$a;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lu0/h$b;)Lu0/h;
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/work/impl/WorkDatabase$a;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p0}, Lu0/h$b;->a(Landroid/content/Context;)Lu0/h$b$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object v0, p1, Lu0/h$b;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lu0/h$b$a;->c(Ljava/lang/String;)Lu0/h$b$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p1, p1, Lu0/h$b;->c:Lu0/h$a;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lu0/h$b$a;->b(Lu0/h$a;)Lu0/h$b$a;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p1, v0}, Lu0/h$b$a;->d(Z)Lu0/h$b$a;

    .line 21
    .line 22
    .line 23
    new-instance p1, Lv0/f;

    .line 24
    .line 25
    invoke-direct {p1}, Lv0/f;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lu0/h$b$a;->a()Lu0/h$b;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {p1, p0}, Lv0/f;->a(Lu0/h$b;)Lu0/h;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
