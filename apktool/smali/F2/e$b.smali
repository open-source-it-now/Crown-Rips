.class LF2/e$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LG2/d$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF2/e;->e(LE2/c;Landroid/graphics/Bitmap$Config;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/util/List;

.field final synthetic b:LF2/e;


# direct methods
.method constructor <init>(LF2/e;Ljava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF2/e$b;->b:LF2/e;

    .line 2
    .line 3
    iput-object p2, p0, LF2/e$b;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(ILandroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(I)LM1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LF2/e$b;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM1/a;

    .line 8
    .line 9
    invoke-static {p0}, LM1/a;->o(LM1/a;)LM1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
