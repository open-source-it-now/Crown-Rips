.class public final synthetic Lj6/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/optimove/reactnative/OptimoveReactNativeModule;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/optimove/reactnative/OptimoveReactNativeModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj6/j;->a:Lcom/optimove/reactnative/OptimoveReactNativeModule;

    .line 5
    .line 6
    iput-object p2, p0, Lj6/j;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lj6/j;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lj6/j;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lj6/j;->a:Lcom/optimove/reactnative/OptimoveReactNativeModule;

    .line 2
    .line 3
    iget-object v1, p0, Lj6/j;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lj6/j;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p0, p0, Lj6/j;->d:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0}, Lcom/optimove/reactnative/OptimoveReactNativeModule;->c(Lcom/optimove/reactnative/OptimoveReactNativeModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
