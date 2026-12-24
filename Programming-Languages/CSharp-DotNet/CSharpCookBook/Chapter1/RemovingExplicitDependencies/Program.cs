using Microsoft.Extensions.DependencyInjection;

class RemovingExplicitDependencies
{
    readonly IDeploymentService service;

    public RemovingExplicitDependencies(IDeploymentService service)
    {
        this.service = service;
    }

    static void Main()
    {
        var services = new ServiceCollection();

        services.AddTransient<DeploymentArtifacts>();
        services.AddTransient<DeploymentRepository>();
        services.AddTransient<IDeploymentService, DeploymentService>();

        ServiceProvider serviceProvider = services.BuildServiceProvider();

        IDeploymentService deploymentService = serviceProvider.GetRequiredService<IDeploymentService>();

        var program = new RemovingExplicitDependencies(deploymentService);

        program.StartDeployment();
    }

    public void StartDeployment()
    {
        service.PerformValidation();
        Console.WriteLine("Validation complete - continuing...");
    }
}


public class DeploymentArtifacts
{
    public void Validate()
    {
        System.Console.WriteLine("Validating deployment artifacts...");
    }
}

public class DeploymentRepository
{
    public void SaveStatus(string status)
    {
        System.Console.WriteLine($"Saving deployment status: {status}");
    }
}

interface IDeploymentService
{
    void PerformValidation();
}

public class DeploymentService : IDeploymentService
{
    readonly DeploymentArtifacts artifacts;
    readonly DeploymentRepository repository;

    public DeploymentService(DeploymentArtifacts artifacts, DeploymentRepository repository)
    {
        this.artifacts = artifacts;
        this.repository = repository;
    }

    public void PerformValidation()
    {
        artifacts.Validate();
        repository.SaveStatus("status");
    }
}