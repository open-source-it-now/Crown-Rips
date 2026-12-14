.class Lcom/facebook/reactnative/androidsdk/c$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/reactnative/androidsdk/c;->K()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/reactnative/androidsdk/c;


# direct methods
.method constructor <init>(Lcom/facebook/reactnative/androidsdk/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/z;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "type"

    .line 6
    .line 7
    const-string v2, "loginFinished"

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "error"

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/facebook/z;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v1, "isCancelled"

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-interface {p1, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 29
    .line 30
    .line 31
    const-string v1, "result"

    .line 32
    .line 33
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 45
    .line 46
    invoke-static {v1}, Lcom/facebook/reactnative/androidsdk/c;->I(Lcom/facebook/reactnative/androidsdk/c;)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-instance v2, Lcom/facebook/reactnative/androidsdk/d;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/facebook/react/uimanager/b0;->e(Landroid/content/Context;)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    invoke-direct {v2, p1, p0, v0}, Lcom/facebook/reactnative/androidsdk/d;-><init>(IILcom/facebook/react/bridge/WritableMap;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->b(Lf4/e;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public b(Lo3/G;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "type"

    .line 6
    .line 7
    const-string v2, "loginFinished"

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "error"

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "isCancelled"

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    iget-object v2, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 29
    .line 30
    invoke-virtual {p1}, Lo3/G;->c()Ljava/util/Set;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-static {v2, v3}, Lcom/facebook/reactnative/androidsdk/c;->J(Lcom/facebook/reactnative/androidsdk/c;Ljava/util/Set;)[Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-static {v2}, Lcom/facebook/react/bridge/Arguments;->fromJavaArgs([Ljava/lang/Object;)Lcom/facebook/react/bridge/WritableNativeArray;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const-string v3, "grantedPermissions"

    .line 43
    .line 44
    invoke-interface {v1, v3, v2}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 45
    .line 46
    .line 47
    iget-object v2, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 48
    .line 49
    invoke-virtual {p1}, Lo3/G;->b()Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v2, p1}, Lcom/facebook/reactnative/androidsdk/c;->J(Lcom/facebook/reactnative/androidsdk/c;Ljava/util/Set;)[Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {p1}, Lcom/facebook/react/bridge/Arguments;->fromJavaArgs([Ljava/lang/Object;)Lcom/facebook/react/bridge/WritableNativeArray;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const-string v2, "declinedPermissions"

    .line 62
    .line 63
    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 64
    .line 65
    .line 66
    const-string p1, "result"

    .line 67
    .line 68
    invoke-interface {v0, p1, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 72
    .line 73
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lcom/facebook/react/bridge/ReactContext;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 80
    .line 81
    invoke-static {v1}, Lcom/facebook/reactnative/androidsdk/c;->I(Lcom/facebook/reactnative/androidsdk/c;)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    new-instance v2, Lcom/facebook/reactnative/androidsdk/d;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/facebook/react/uimanager/b0;->e(Landroid/content/Context;)I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    invoke-direct {v2, p1, p0, v0}, Lcom/facebook/reactnative/androidsdk/d;-><init>(IILcom/facebook/react/bridge/WritableMap;)V

    .line 98
    .line 99
    .line 100
    invoke-interface {v1, v2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->b(Lf4/e;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public onCancel()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "type"

    .line 6
    .line 7
    const-string v2, "loginFinished"

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "error"

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "isCancelled"

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v2, "result"

    .line 29
    .line 30
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    .line 40
    .line 41
    iget-object v2, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 42
    .line 43
    invoke-static {v2}, Lcom/facebook/reactnative/androidsdk/c;->I(Lcom/facebook/reactnative/androidsdk/c;)Lcom/facebook/react/uimanager/events/EventDispatcher;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Lcom/facebook/reactnative/androidsdk/d;

    .line 48
    .line 49
    invoke-static {v1}, Lcom/facebook/react/uimanager/b0;->e(Landroid/content/Context;)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/c$b;->a:Lcom/facebook/reactnative/androidsdk/c;

    .line 54
    .line 55
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    invoke-direct {v3, v1, p0, v0}, Lcom/facebook/reactnative/androidsdk/d;-><init>(IILcom/facebook/react/bridge/WritableMap;)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->b(Lf4/e;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lo3/G;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/reactnative/androidsdk/c$b;->b(Lo3/G;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
