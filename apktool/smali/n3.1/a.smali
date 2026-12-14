.class public final synthetic Ln3/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/net/URL;

.field public final synthetic b:Lkotlin/jvm/internal/E;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/util/concurrent/locks/ReentrantLock;

.field public final synthetic e:Ljava/util/concurrent/locks/Condition;


# direct methods
.method public synthetic constructor <init>(Ljava/net/URL;Lkotlin/jvm/internal/E;Ljava/lang/String;Ljava/util/concurrent/locks/ReentrantLock;Ljava/util/concurrent/locks/Condition;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ln3/a;->a:Ljava/net/URL;

    .line 5
    .line 6
    iput-object p2, p0, Ln3/a;->b:Lkotlin/jvm/internal/E;

    .line 7
    .line 8
    iput-object p3, p0, Ln3/a;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Ln3/a;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 11
    .line 12
    iput-object p5, p0, Ln3/a;->e:Ljava/util/concurrent/locks/Condition;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Ln3/a;->a:Ljava/net/URL;

    .line 2
    .line 3
    iget-object v1, p0, Ln3/a;->b:Lkotlin/jvm/internal/E;

    .line 4
    .line 5
    iget-object v2, p0, Ln3/a;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Ln3/a;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    .line 9
    iget-object p0, p0, Ln3/a;->e:Ljava/util/concurrent/locks/Condition;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, p0}, Ln3/b;->a(Ljava/net/URL;Lkotlin/jvm/internal/E;Ljava/lang/String;Ljava/util/concurrent/locks/ReentrantLock;Ljava/util/concurrent/locks/Condition;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
