.class Lf2/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lf2/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/a;->a(I)Lf2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lf2/a;


# direct methods
.method constructor <init>(Lf2/a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf2/a$a;->b:Lf2/a;

    .line 2
    .line 3
    iput p2, p0, Lf2/a$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public l(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/a$a;->b:Lf2/a;

    .line 2
    .line 3
    iget p0, p0, Lf2/a$a;->a:I

    .line 4
    .line 5
    invoke-virtual {v0, p0, p1}, Lf2/a;->f(ILandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public s()Landroid/graphics/drawable/Drawable;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/a$a;->b:Lf2/a;

    .line 2
    .line 3
    iget p0, p0, Lf2/a$a;->a:I

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lf2/a;->b(I)Landroid/graphics/drawable/Drawable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
