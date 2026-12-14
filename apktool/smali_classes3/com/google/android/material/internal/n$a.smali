.class Lcom/google/android/material/internal/n$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LN/F;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/internal/n;->b(Landroid/view/View;Lcom/google/android/material/internal/n$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/internal/n$c;

.field final synthetic b:Lcom/google/android/material/internal/n$d;


# direct methods
.method constructor <init>(Lcom/google/android/material/internal/n$c;Lcom/google/android/material/internal/n$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/internal/n$a;->a:Lcom/google/android/material/internal/n$c;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/google/android/material/internal/n$a;->b:Lcom/google/android/material/internal/n$d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;LN/x0;)LN/x0;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/internal/n$a;->a:Lcom/google/android/material/internal/n$c;

    .line 2
    .line 3
    new-instance v1, Lcom/google/android/material/internal/n$d;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/google/android/material/internal/n$a;->b:Lcom/google/android/material/internal/n$d;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/google/android/material/internal/n$d;-><init>(Lcom/google/android/material/internal/n$d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, p1, p2, v1}, Lcom/google/android/material/internal/n$c;->a(Landroid/view/View;LN/x0;Lcom/google/android/material/internal/n$d;)LN/x0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
