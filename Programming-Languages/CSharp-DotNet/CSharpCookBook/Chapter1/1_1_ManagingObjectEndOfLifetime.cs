// Problem
// Your application is crashing because of excessive resource usage.

using System.IO;


using (var deployer = new DeploymentProcess())
{
    deployer.CheckStatus();
}


public class DeploymentProcess : IDisposable
{
    bool disposed = false;

    readonly StreamWriter report = new StreamWriter("report.txt");

    public bool CheckStatus()
    {
        report.WriteLine($"{DateTime.Now} Application Deployed.");
        // Simulate checking the status of a deployment process
        return true;
    }

    protected virtual void Dispose(bool disposing)
    {
        if (!disposed)
        {
            if (disposing)
            {
                // dispose managed resources
            }
            report?.Close();
            disposed = true;
        }
    }

    ~DeploymentProcess()
    {
        // Finalizer calls Dispose with false to release unmanaged resources
        Dispose(false);
    }

    public void Dispose()
    {
        // Dispose of managed resources
        Dispose(disposing: true);
        GC.SuppressFinalize(this);
    }
}

