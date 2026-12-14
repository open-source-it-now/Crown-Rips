.class final LA7/b$b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/b$b;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/view/View;

.field final synthetic b:LA7/b;


# direct methods
.method constructor <init>(Landroid/view/View;LA7/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/b$b$a;->a:Landroid/view/View;

    .line 2
    .line 3
    iput-object p2, p0, LA7/b$b$a;->b:LA7/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LA7/b$b$a;->a:Landroid/view/View;

    .line 2
    .line 3
    new-instance v1, LA7/b$b$a$a;

    .line 4
    .line 5
    iget-object p0, p0, LA7/b$b$a;->b:LA7/b;

    .line 6
    .line 7
    invoke-direct {v1, p0}, LA7/b$b$a$a;-><init>(LA7/b;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnSystemUiVisibilityChangeListener(Landroid/view/View$OnSystemUiVisibilityChangeListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
