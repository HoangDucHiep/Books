using Microsoft.Extensions.DependencyInjection;

var serviceCollection = new ServiceCollection();
serviceCollection.AddTransient<IValidatorFactory, ValidatorFactory>();
var serviceProvider = serviceCollection.BuildServiceProvider();

var validatorFactory = serviceProvider.GetService<IValidatorFactory>();
var validator = validatorFactory!.CreateValidator();
validator.Validate();

// because it does not have interface, so to use IoC, we need to create a wrapper
public class ThirdPartyService
{
    public void Validate()
    {
        Console.WriteLine("Third-party validated.");
    }
}


public interface IValidatorFactory
{
    ThirdPartyService CreateValidator();
}


public class ValidatorFactory : IValidatorFactory
{
    public ThirdPartyService CreateValidator()
    {
        return new ThirdPartyService();
    }
}

