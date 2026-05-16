#include <stdio.h>
#include <mpi.h>

int main(int argc, char *argv[])
{
    int rank, size;

    int num[20];

    // Initialize MPI
    MPI_Init(&argc, &argv);

    // Get processor rank
    MPI_Comm_rank(MPI_COMM_WORLD, &rank);

    // Get total number of processors
    MPI_Comm_size(MPI_COMM_WORLD, &size);

    // Fill array with values 1 to 20
    for(int i = 0; i < 20; i++)
    {
        num[i] = i + 1;
    }

    // MASTER PROCESS
    if(rank == 0)
    {
        int received_sum[4];

        printf("\n===== MASTER PROCESS =====\n");

        // Send 5 elements to each worker process
        for(int i = 1; i < 4; i++)
        {
            printf("Sending elements to Processor %d\n", i);

            MPI_Send(&num[i * 5],      // starting address
                     5,                // number of elements
                     MPI_INT,          // datatype
                     i,                // destination rank
                     1,                // tag
                     MPI_COMM_WORLD);
        }

        // Calculate local sum for Processor 0
        int local_sum = 0;

        printf("\nProcessor 0 received: ");

        for(int i = 0; i < 5; i++)
        {
            printf("%d ", num[i]);

            local_sum += num[i];
        }

        printf("\nLocal Sum at Processor 0 = %d\n",
                local_sum);

        // Receive sums from worker processors
        for(int i = 1; i < 4; i++)
        {
            MPI_Recv(&received_sum[i],
                     1,
                     MPI_INT,
                     i,
                     1,
                     MPI_COMM_WORLD,
                     MPI_STATUS_IGNORE);
        }

        // Calculate final sum
        int final_sum = local_sum;

        for(int i = 1; i < 4; i++)
        {
            final_sum += received_sum[i];
        }

        printf("\n===== FINAL RESULT =====\n");
        printf("Final Sum = %d\n", final_sum);
    }

    // WORKER PROCESSORS
    else
    {
        int k[5];

        // Receive data from master
        MPI_Recv(k,
                 5,
                 MPI_INT,
                 0,
                 1,
                 MPI_COMM_WORLD,
                 MPI_STATUS_IGNORE);

        int local_sum = 0;

        printf("\nProcessor %d received: ",
                rank);

        // Calculate local sum
        for(int i = 0; i < 5; i++)
        {
            printf("%d ", k[i]);

            local_sum += k[i];
        }

        printf("\nLocal Sum at Processor %d = %d\n",
                rank,
                local_sum);

        // Send local sum back to master
        MPI_Send(&local_sum,
                 1,
                 MPI_INT,
                 0,
                 1,
                 MPI_COMM_WORLD);
    }

    // End MPI
    MPI_Finalize();

    return 0;
}