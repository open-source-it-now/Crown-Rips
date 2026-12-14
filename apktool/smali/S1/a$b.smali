.class LS1/a$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS1/a;->m()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LS1/e;

.field final synthetic b:LS1/a;


# direct methods
.method constructor <init>(LS1/a;LS1/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/a$b;->b:LS1/a;

    .line 2
    .line 3
    iput-object p2, p0, LS1/a$b;->a:LS1/e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, LS1/a$b;->a:LS1/e;

    .line 2
    .line 3
    iget-object p0, p0, LS1/a$b;->b:LS1/a;

    .line 4
    .line 5
    invoke-interface {v0, p0}, LS1/e;->d(LS1/c;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
